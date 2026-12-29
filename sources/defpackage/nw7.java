package defpackage;
public final class nw7 extends ff9 {
    public static final nw7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(ff9.b);
    }

    public static nw7 a() {
        if (ff9.a) {
            return new Exception();
        }
        return c;
    }
}
