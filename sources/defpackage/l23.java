package defpackage;
public final class l23 {
    public static final l23 a;
    public static final l23[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new l23[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static l23 valueOf(String str) {
        return (l23) Enum.valueOf(l23.class, str);
    }

    public static l23[] values() {
        return (l23[]) b.clone();
    }
}
