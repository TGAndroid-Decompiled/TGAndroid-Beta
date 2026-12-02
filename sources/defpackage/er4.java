package defpackage;
public final class er4 extends ka9 {
    public static final er4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(ka9.b);
    }

    public static er4 a() {
        if (ka9.a) {
            return new Exception();
        }
        return c;
    }
}
