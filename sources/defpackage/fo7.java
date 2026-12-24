package defpackage;
public final class fo7 extends Exception {
    public final byte a;

    public fo7(String str, Throwable th) {
        super(str, th);
        saf.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public fo7(String str, int i) {
        super(str);
        saf.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
