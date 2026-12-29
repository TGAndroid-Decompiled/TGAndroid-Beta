package defpackage;
public final class eo7 extends Exception {
    public final byte a;

    public eo7(String str, Throwable th) {
        super(str, th);
        ryh.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public eo7(String str, int i) {
        super(str);
        ryh.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
