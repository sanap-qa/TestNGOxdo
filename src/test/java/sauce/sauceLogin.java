package sauce;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class sauceLogin {
    static WebDriver driver;
    static WebDriverWait wait;
    static ExtentReports extent;
    ExtentTest test;

    @BeforeClass
    public void setup() {

        extent = reportManager.getReportObject();
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    @Test(priority = 1)
    public void login()
    {
        test = extent.createTest("login");
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        wait.until(ExpectedConditions.urlContains("inventory"));
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        test.pass("Login Successfully");

    }


    @Test(priority = 2, dependsOnMethods = "login")
    public void addcart() {

        test = extent.createTest("Add To Cart Test");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack"))).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_name")));
        Assert.assertEquals(item.getText(), "Sauce Labs Backpack");
        test.pass("Product added successfully");
    }

    @Test(priority = 3, dependsOnMethods = "addcart")
    public void checkout() {
        test = extent.createTest("Checkout Test");

        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();

        driver.findElement(By.id("first-name")).sendKeys("Sana");
        driver.findElement(By.id("last-name")).sendKeys("P");
        driver.findElement(By.id("postal-code")).sendKeys("679234");
        driver.findElement(By.id("continue")).click();

        wait.until(ExpectedConditions.urlContains("checkout-step-two"));

        WebElement summary = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("summary_info")));

        Assert.assertTrue(summary.isDisplayed());
        test.pass("Checkout Successfully");
    }

    @Test(priority = 4, dependsOnMethods = "checkout")
    public void finish(){
        test = extent.createTest("Finish Test");
        driver.findElement(By.id("finish")).click();

    }

    @AfterClass
    public void tearDown() {
        driver.quit();
        extent.flush();
    }























































































































































}

