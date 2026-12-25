package defpackage;
public class p60 extends Exception {
    public p60(String str) {
        super(str);
        rjf.g(str, "Detail message must not be empty");
    }
}
