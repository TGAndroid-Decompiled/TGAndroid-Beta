package defpackage;
public final class bt7 extends sb9 {
    public static final bt7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(sb9.b);
    }

    public static bt7 a() {
        if (sb9.a) {
            return new Exception();
        }
        return c;
    }
}
