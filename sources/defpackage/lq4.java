package defpackage;
public final class lq4 extends r99 {
    public static final lq4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(r99.b);
    }

    public static lq4 a() {
        if (r99.a) {
            return new Exception();
        }
        return c;
    }
}
