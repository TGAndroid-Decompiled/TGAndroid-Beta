package defpackage;
public final class qk7 extends Exception {
    public final byte a;

    public qk7(String str, Throwable th) {
        super(str, th);
        v2f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public qk7(String str, int i) {
        super(str);
        v2f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
