package defpackage;
public final class fs7 extends u99 {
    public static final fs7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(u99.b);
    }

    public static fs7 a() {
        if (u99.a) {
            return new Exception();
        }
        return c;
    }
}
