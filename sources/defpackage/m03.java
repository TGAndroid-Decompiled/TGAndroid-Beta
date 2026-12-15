package defpackage;
public final class m03 {
    public static final m03 a;
    public static final m03[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new m03[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static m03 valueOf(String str) {
        return (m03) Enum.valueOf(m03.class, str);
    }

    public static m03[] values() {
        return (m03[]) b.clone();
    }
}
