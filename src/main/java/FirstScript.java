import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FirstScript {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        Thread.sleep(3000); //cải tiến = wait
        By byTxtUsername = By.name("username");
        WebElement txtUsername = driver.findElement(byTxtUsername);
        txtUsername.sendKeys("Admin");

        WebElement txtPassword = driver.findElement(By.name("password"));
        txtPassword.sendKeys("admin123");

        Thread.sleep(3000);

        WebElement btnLogin = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
        btnLogin.click();
        Thread.sleep(2000);


        WebElement menuItemAdmin = driver.findElement(By.xpath("//span[text()='Admin']"));
        Thread.sleep(2000);
        menuItemAdmin.click();

        By bytxtUsernameInput = By.xpath("//label[text()='Username']/ancestor::div[1]/following-sibling::div//input");
        Thread.sleep(2000);
        WebElement txtUsernameInput = driver.findElement(bytxtUsernameInput);
        txtUsernameInput.sendKeys("Thanh Xuân");
        Thread.sleep(2000);

        // Khai báo locator cho nút Reset
        By bybtnReset = By.xpath("//button[normalize-space()='Reset']");
        Thread.sleep(2000);
        // Tìm element nút Reset trên giao diện
        WebElement btnReset = driver.findElement(bybtnReset);
        WebElement firstRowBeforeReset = driver.findElement(By.xpath("(//div[@class='oxd-table-card'])[1]"));
        btnReset.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //Chờ đến khi element này KHÔNG CÒN TỒN TẠI trong DOM
        wait.until(ExpectedConditions.stalenessOf(firstRowBeforeReset));

        By byFirstRowAfterReset =
                By.xpath("(//div[@class='oxd-table-body']//div[@class='oxd-table-card'])[1]");
        wait.until(ExpectedConditions.presenceOfElementLocated(byFirstRowAfterReset));
        By byFirstCheckbox =
                By.xpath("(//div[@class='oxd-table-body']//div[@class='oxd-table-card'])[2]" +
                        "//div[contains(@class,'oxd-table-card-cell-checkbox')]");
        WebElement chkFirstRow =
                wait.until(ExpectedConditions.elementToBeClickable(byFirstCheckbox));
        chkFirstRow.click();
        System.out.println("✅ Đã click checkbox đầu tiên sau khi reload");


        Thread.sleep(5000);
        driver.quit();
    }
}
