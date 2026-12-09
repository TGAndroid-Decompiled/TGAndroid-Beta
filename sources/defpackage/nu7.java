package defpackage;
public final class nu7 extends gd9 {
    public static final nu7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(gd9.b);
    }

    public static nu7 a() {
        if (gd9.a) {
            return new Exception();
        }
        return c;
    }
}
