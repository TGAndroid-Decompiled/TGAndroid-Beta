package defpackage;
public final class pk7 extends Exception {
    public final byte a;

    public pk7(String str, Throwable th) {
        super(str, th);
        u2f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public pk7(String str, int i) {
        super(str);
        u2f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
