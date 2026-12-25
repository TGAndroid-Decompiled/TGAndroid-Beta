package defpackage;
public final class e28 extends ul9 {
    public static final e28 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(ul9.b);
    }

    public static e28 a() {
        if (ul9.a) {
            return new Exception();
        }
        return c;
    }
}
