package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // TODO: write your tests here

    @ParameterizedTest
    @CsvSource({
            "2, 3, 5",
            "-2, -3, -5",
            "-5, 3, -2",
            "0, 0, 0",
            "-4, 0, -4",
            "-0.5, 0.25, -0.25",
            "0.1, 0.2, 0.3"
    })
    void addReturnsSumForDefaultValues(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "2, 3, -1",
            "-2, -3, 1",
            "-5, 3, -8",
            "0, 0, 0",
            "-4, 0, -4",
            "-0.5, 0.25, -0.75",
            "0.1, 0.2, -0.1"
    })
    void subtractReturnDifferenceForDefaultValues(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }



    @Test
    void multiplyReturnsProductOfTwoZeroNumbers() {
        assertEquals(0.0, calculator.multiply(0.0, 0.0), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "3, 2, 6",
            "-3, 2, -6",
            "-3, -2, 6",
            "-1, 7, -7",
            "5, 0, 0",
            "0.5, 4, 2",
            "0.25, 0.25, 0.0625"
    })
    void multiplyReturnsProductForDefaultValues(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }


    @ParameterizedTest
    @CsvSource({
            "7, 2, 3.5",
            "-8, 2, -4",
            "-6, -3, 2",
            "1, 4, 0.25",
            "0, 5, 0",
            "9, 1, 9"
    })
    void divideReturnsResultForDefaultValues(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    @Test
    void divideCheckIfDoesntRoundInfinitNumber() {
        assertNotEquals(0.3, calculator.divide(1.0, 3.0), DELTA);
    }

    @Test
    void divideByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0.5, 0));
    }


    @ParameterizedTest
    @CsvSource({
            "2, 3, 8",
            "3, 2, 9",
            "-2, 3, -8",
            "-2, 4, 16",
            "2, 1, 2",
            "2, 0, 1",
            "-2, 0, 1",
            "0, 5, 0",
            "2, -2, 0.25",
            "2, -3, 0.125",
            "-1, 5, -1",
            "10, -1, 0.1"
    })
    void powerReturnsResultForTDefaultValues(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @Test
    void powerOfZeroWithNegativeExponentThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -2));
    }

    @Test
    void powerOverflowThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.power(2.0, 1024));
    }

    @Test
    void powerNegativeOverflowThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.power(-2.0, 1025));
    }


    @ParameterizedTest
    @CsvSource({
            "9, 3",
            "0, 0",
            "1, 1",
            "2.25, 1.5",
            "0.25, 0.5",
            "10000, 100",
            "0.01, 0.1"
    })
    void sqrtReturnsRootForDefaultValues(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    @Test
    void sqrtOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-9));
    }


    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "2, 2",
            "3, 6",
            "4, 24",
            "5, 120",
            "6, 720",
            "7, 5040",
            "8, 40320",
            "9, 362880",
            "10, 3628800",
    })
    void factorialReturnsValueForFirstTenInputs(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    @Test
    void factorialOverflowsLongThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(28));
    }

    @Test
    void factorialOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-5));
    }
}
