package defpackage;
public final class dz2 {
    public static final dz2 a;
    public static final dz2 b;
    public static final dz2[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new dz2[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static dz2 valueOf(String str) {
        return (dz2) Enum.valueOf(dz2.class, str);
    }

    public static dz2[] values() {
        return (dz2[]) c.clone();
    }
}
