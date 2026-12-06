package defpackage;
public final class it7 extends bc9 {
    public static final it7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(bc9.b);
    }

    public static it7 a() {
        if (bc9.a) {
            return new Exception();
        }
        return c;
    }
}
