package defpackage;
public final class av7 extends ce9 {
    public static final av7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(ce9.b);
    }

    public static av7 a() {
        if (ce9.a) {
            return new Exception();
        }
        return c;
    }
}
