package defpackage;
public final class cu7 extends Exception {
    public final byte a;

    public cu7(String str, Throwable th) {
        super(str, th);
        g4h.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public cu7(String str, int i) {
        super(str);
        g4h.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
