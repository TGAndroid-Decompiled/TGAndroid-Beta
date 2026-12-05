package defpackage;
public final class nr4 extends sb9 {
    public static final nr4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(sb9.b);
    }

    public static nr4 a() {
        if (sb9.a) {
            return new Exception();
        }
        return c;
    }
}
