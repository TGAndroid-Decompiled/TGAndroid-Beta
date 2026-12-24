package defpackage;
public final class l03 {
    public static final l03 a;
    public static final l03 b;
    public static final l03[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new l03[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static l03 valueOf(String str) {
        return (l03) Enum.valueOf(l03.class, str);
    }

    public static l03[] values() {
        return (l03[]) c.clone();
    }
}
