package defpackage;
public final class sz2 {
    public static final sz2 a;
    public static final sz2 b;
    public static final sz2[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new sz2[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static sz2 valueOf(String str) {
        return (sz2) Enum.valueOf(sz2.class, str);
    }

    public static sz2[] values() {
        return (sz2[]) c.clone();
    }
}
