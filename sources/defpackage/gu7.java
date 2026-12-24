package defpackage;
public final class gu7 extends Exception {
    public final byte a;

    public gu7(String str, Throwable th) {
        super(str, th);
        zkf.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public gu7(String str, int i) {
        super(str);
        zkf.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
