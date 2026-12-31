package defpackage;
public final class dy2 {
    public static final dy2 a;
    public static final dy2[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new dy2[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static dy2 valueOf(String str) {
        return (dy2) Enum.valueOf(dy2.class, str);
    }

    public static dy2[] values() {
        return (dy2[]) b.clone();
    }
}
