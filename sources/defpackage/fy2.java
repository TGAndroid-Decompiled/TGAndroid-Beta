package defpackage;
public final class fy2 {
    public static final fy2 a;
    public static final fy2 b;
    public static final fy2[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new fy2[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static fy2 valueOf(String str) {
        return (fy2) Enum.valueOf(fy2.class, str);
    }

    public static fy2[] values() {
        return (fy2[]) c.clone();
    }
}
