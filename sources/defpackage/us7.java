package defpackage;
public final class us7 extends Exception {
    public final byte a;

    public us7(String str, Throwable th) {
        super(str, th);
        mif.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public us7(String str, int i) {
        super(str);
        mif.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
