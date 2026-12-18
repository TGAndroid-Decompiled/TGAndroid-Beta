package defpackage;
public final class fw4 extends al9 {
    public static final fw4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(al9.b);
    }

    public static fw4 a() {
        if (al9.a) {
            return new Exception();
        }
        return c;
    }
}
