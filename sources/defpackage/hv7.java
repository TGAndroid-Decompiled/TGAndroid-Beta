package defpackage;
public final class hv7 extends nd9 {
    public static final hv7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(nd9.b);
    }

    public static hv7 a() {
        if (nd9.a) {
            return new Exception();
        }
        return c;
    }
}
