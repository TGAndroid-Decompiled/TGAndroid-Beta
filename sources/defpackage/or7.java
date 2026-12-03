package defpackage;
public final class or7 extends la9 {
    public static final or7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(la9.b);
    }

    public static or7 a() {
        if (la9.a) {
            return new Exception();
        }
        return c;
    }
}
