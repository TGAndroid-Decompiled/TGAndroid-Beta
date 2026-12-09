package defpackage;
public final class c03 {
    public static final c03 a;
    public static final c03[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new c03[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static c03 valueOf(String str) {
        return (c03) Enum.valueOf(c03.class, str);
    }

    public static c03[] values() {
        return (c03[]) b.clone();
    }
}
