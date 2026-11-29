package defpackage;
public final class oi7 extends Exception {
    public final byte a;

    public oi7(String str, Throwable th) {
        super(str, th);
        hze.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public oi7(String str, int i) {
        super(str);
        hze.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
