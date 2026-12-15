package defpackage;
public final class dv7 extends fe9 {
    public static final dv7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(fe9.b);
    }

    public static dv7 a() {
        if (fe9.a) {
            return new Exception();
        }
        return c;
    }
}
