package defpackage;
public final class i23 {
    public static final i23 a;
    public static final i23 b;
    public static final i23 c;
    public static final i23 d;
    public static final i23 e;
    public static final i23[] f;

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
        f = new i23[]{r0, r1, r3, r5, r7};
    }

    public static i23 valueOf(String str) {
        return (i23) Enum.valueOf(i23.class, str);
    }

    public static i23[] values() {
        return (i23[]) f.clone();
    }
}
