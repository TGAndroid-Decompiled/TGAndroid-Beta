package defpackage;
public final class jx4 extends um9 {
    public static final jx4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(um9.b);
    }

    public static jx4 a() {
        if (um9.a) {
            return new Exception();
        }
        return c;
    }
}
