package defpackage;
public final class st9 {
    public static final st9 a;
    public static final st9 b;
    public static final st9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new st9[]{r0, r1};
    }

    public static st9 valueOf(String str) {
        return (st9) Enum.valueOf(st9.class, str);
    }

    public static st9[] values() {
        return (st9[]) c.clone();
    }
}
