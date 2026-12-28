package defpackage;
public final class et4 extends nd9 {
    public static final et4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(nd9.b);
    }

    public static et4 a() {
        if (nd9.a) {
            return new Exception();
        }
        return c;
    }
}
