import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ShiftCipherTest {

    ShiftCipher cipher = new ShiftCipher();

    @Test
    public void testTC01_Uppercase() {
        assertEquals("VRIWZDUH", cipher.shift("SOFTWARE", 3));
    }

    @Test
    public void testTC02_Lowercase() {
        assertEquals("VRIWZDUH", cipher.shift("software", 3));
    }

    @Test
    public void testTC03_PositiveCase() {
        assertEquals("D123", cipher.shift("A123", 3));
    }

    @Test
    public void testTC04_NegativeCase() {
        assertThrows(IllegalArgumentException.class, () -> {
            cipher.shift("สวัสดี", 3);
        });
    }
}