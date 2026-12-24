package defpackage;
public final class j03 {
    public static final j03 a;
    public static final j03[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new j03[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static j03 valueOf(String str) {
        return (j03) Enum.valueOf(j03.class, str);
    }

    public static j03[] values() {
        return (j03[]) b.clone();
    }
}
