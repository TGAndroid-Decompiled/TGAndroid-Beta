package defpackage;
public final class vr4 extends gd9 {
    public static final vr4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(gd9.b);
    }

    public static vr4 a() {
        if (gd9.a) {
            return new Exception();
        }
        return c;
    }
}
