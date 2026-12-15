package defpackage;
public final class bn7 extends Exception {
    public final byte a;

    public bn7(String str, Throwable th) {
        super(str, th);
        l7f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public bn7(String str, int i) {
        super(str);
        l7f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
