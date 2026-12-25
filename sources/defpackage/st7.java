package defpackage;
public final class st7 extends Exception {
    public final byte a;

    public st7(String str, Throwable th) {
        super(str, th);
        rjf.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public st7(String str, int i) {
        super(str);
        rjf.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
