package defpackage;
public final class bl7 extends Exception {
    public final byte a;

    public bl7(String str, Throwable th) {
        super(str, th);
        n4f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public bl7(String str, int i) {
        super(str);
        n4f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
