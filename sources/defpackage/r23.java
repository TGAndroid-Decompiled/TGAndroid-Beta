package defpackage;
public final class r23 {
    public static final r23 a;
    public static final r23[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new r23[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static r23 valueOf(String str) {
        return (r23) Enum.valueOf(r23.class, str);
    }

    public static r23[] values() {
        return (r23[]) b.clone();
    }
}
