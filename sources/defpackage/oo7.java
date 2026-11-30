package defpackage;
public final class oo7 extends j79 {
    public static final oo7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(j79.b);
    }

    public static oo7 a() {
        if (j79.a) {
            return new Exception();
        }
        return c;
    }
}
