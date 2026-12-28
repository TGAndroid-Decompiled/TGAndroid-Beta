package defpackage;
public final class qz2 {
    public static final qz2 a;
    public static final qz2[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new qz2[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static qz2 valueOf(String str) {
        return (qz2) Enum.valueOf(qz2.class, str);
    }

    public static qz2[] values() {
        return (qz2[]) b.clone();
    }
}
