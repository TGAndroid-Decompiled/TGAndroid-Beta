package defpackage;
public final class bv7 extends de9 {
    public static final bv7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(de9.b);
    }

    public static bv7 a() {
        if (de9.a) {
            return new Exception();
        }
        return c;
    }
}
