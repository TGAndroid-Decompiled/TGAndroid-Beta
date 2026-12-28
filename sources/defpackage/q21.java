package defpackage;
public final class q21 {
    public static final q21 a;
    public static final q21 b;
    public static final q21 c;
    public static final q21[] d;

    static {
        ?? r0 = new Enum("SUSPEND", 0);
        a = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        b = r1;
        ?? r3 = new Enum("DROP_LATEST", 2);
        c = r3;
        d = new q21[]{r0, r1, r3};
    }

    public static q21 valueOf(String str) {
        return (q21) Enum.valueOf(q21.class, str);
    }

    public static q21[] values() {
        return (q21[]) d.clone();
    }
}
