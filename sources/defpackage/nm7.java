package defpackage;
public final class nm7 extends Exception {
    public final byte a;

    public nm7(String str, Throwable th) {
        super(str, th);
        o5f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public nm7(String str, int i) {
        super(str);
        o5f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
