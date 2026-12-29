package defpackage;
public final class ft4 extends ff9 {
    public static final ft4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(ff9.b);
    }

    public static ft4 a() {
        if (ff9.a) {
            return new Exception();
        }
        return c;
    }
}
