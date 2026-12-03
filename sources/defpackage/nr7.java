package defpackage;
public final class nr7 extends ja9 {
    public static final nr7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(ja9.b);
    }

    public static nr7 a() {
        if (ja9.a) {
            return new Exception();
        }
        return c;
    }
}
