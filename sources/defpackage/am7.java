package defpackage;
public final class am7 extends Exception {
    public final byte a;

    public am7(String str, Throwable th) {
        super(str, th);
        f5f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public am7(String str, int i) {
        super(str);
        f5f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
