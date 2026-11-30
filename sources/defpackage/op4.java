package defpackage;
public final class op4 extends p89 {
    public static final op4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(p89.b);
    }

    public static op4 a() {
        if (p89.a) {
            return new Exception();
        }
        return c;
    }
}
