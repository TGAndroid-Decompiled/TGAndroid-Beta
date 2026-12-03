package defpackage;
public final class dr4 extends ja9 {
    public static final dr4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(ja9.b);
    }

    public static dr4 a() {
        if (ja9.a) {
            return new Exception();
        }
        return c;
    }
}
