package defpackage;
public final class d18 extends al9 {
    public static final d18 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(al9.b);
    }

    public static d18 a() {
        if (al9.a) {
            return new Exception();
        }
        return c;
    }
}
