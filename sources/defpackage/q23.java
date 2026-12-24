package defpackage;
public final class q23 {
    public static final q23 a;
    public static final q23 b;
    public static final q23 c;
    public static final q23 d;
    public static final q23 e;
    public static final q23[] f;

    static {
        ?? r0 = new Enum("CPU_ACQUIRED", 0);
        a = r0;
        ?? r1 = new Enum("BLOCKING", 1);
        b = r1;
        ?? r3 = new Enum("PARKING", 2);
        c = r3;
        ?? r5 = new Enum("DORMANT", 3);
        d = r5;
        ?? r7 = new Enum("TERMINATED", 4);
        e = r7;
        f = new q23[]{r0, r1, r3, r5, r7};
    }

    public static q23 valueOf(String str) {
        return (q23) Enum.valueOf(q23.class, str);
    }

    public static q23[] values() {
        return (q23[]) f.clone();
    }
}
