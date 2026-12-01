package defpackage;
public final class bz2 {
    public static final bz2 a;
    public static final bz2 b;
    public static final bz2[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new bz2[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static bz2 valueOf(String str) {
        return (bz2) Enum.valueOf(bz2.class, str);
    }

    public static bz2[] values() {
        return (bz2[]) c.clone();
    }
}
