package defpackage;
public final class gy2 {
    public static final gy2 a;
    public static final gy2[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new gy2[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static gy2 valueOf(String str) {
        return (gy2) Enum.valueOf(gy2.class, str);
    }

    public static gy2[] values() {
        return (gy2[]) b.clone();
    }
}
