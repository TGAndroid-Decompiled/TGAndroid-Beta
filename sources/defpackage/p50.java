package defpackage;
public class p50 extends Exception {
    public p50(String str) {
        super(str);
        mif.g(str, "Detail message must not be empty");
    }
}
