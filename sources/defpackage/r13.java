package defpackage;
public final class r13 {
    public static final r13 a;
    public static final r13[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new r13[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static r13 valueOf(String str) {
        return (r13) Enum.valueOf(r13.class, str);
    }

    public static r13[] values() {
        return (r13[]) b.clone();
    }
}
