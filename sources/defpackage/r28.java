package defpackage;
public final class r28 extends um9 {
    public static final r28 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(um9.b);
    }

    public static r28 a() {
        if (um9.a) {
            return new Exception();
        }
        return c;
    }
}
