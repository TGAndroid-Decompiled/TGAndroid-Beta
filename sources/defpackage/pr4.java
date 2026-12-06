package defpackage;
public final class pr4 extends bc9 {
    public static final pr4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(bc9.b);
    }

    public static pr4 a() {
        if (bc9.a) {
            return new Exception();
        }
        return c;
    }
}
