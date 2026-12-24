package defpackage;
public final class t23 {
    public static final t23 a;
    public static final t23[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new t23[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static t23 valueOf(String str) {
        return (t23) Enum.valueOf(t23.class, str);
    }

    public static t23[] values() {
        return (t23[]) b.clone();
    }
}
