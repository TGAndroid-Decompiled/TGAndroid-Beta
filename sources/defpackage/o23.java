package defpackage;
public final class o23 {
    public static final o23 a;
    public static final o23 b;
    public static final o23 c;
    public static final o23 d;
    public static final o23 e;
    public static final o23[] f;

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
        f = new o23[]{r0, r1, r3, r5, r7};
    }

    public static o23 valueOf(String str) {
        return (o23) Enum.valueOf(o23.class, str);
    }

    public static o23[] values() {
        return (o23[]) f.clone();
    }
}
