package defpackage;
public final class t23 {
    public static final t23 a;
    public static final t23 b;
    public static final t23[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new t23[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static t23 valueOf(String str) {
        return (t23) Enum.valueOf(t23.class, str);
    }

    public static t23[] values() {
        return (t23[]) c.clone();
    }
}
