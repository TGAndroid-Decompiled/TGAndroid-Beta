package defpackage;
public final class sh7 extends Exception {
    public final byte a;

    public sh7(String str, Throwable th) {
        super(str, th);
        vye.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public sh7(String str, int i) {
        super(str);
        vye.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
