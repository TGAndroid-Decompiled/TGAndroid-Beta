package defpackage;
public final class gs4 extends zd9 {
    public static final gs4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(zd9.b);
    }

    public static gs4 a() {
        if (zd9.a) {
            return new Exception();
        }
        return c;
    }
}
