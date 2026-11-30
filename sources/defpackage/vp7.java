package defpackage;
public final class vp7 extends p89 {
    public static final vp7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(p89.b);
    }

    public static vp7 a() {
        if (p89.a) {
            return new Exception();
        }
        return c;
    }
}
