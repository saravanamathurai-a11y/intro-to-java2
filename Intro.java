public class Intro {
    public static void main (String[] arg) {
        System.out.println("Hello World");
        int a = 5;
        int b = 7;
        System.out.println("Addition:" + (a + b));
        System.out.println("Subtraction:" + (a - b));
        System.out.println("Multiplication:" + (a * b));
        System.out.println("Division:" + (a / b));
        System.out.println("Modulo:" + (a % b));
        System.out.println("Unary:" + (a++));
        System.out.println("Unary:" + (++a));
        int c = ++a - b++;
        System.out.println("Answer is" + c);
    }
}