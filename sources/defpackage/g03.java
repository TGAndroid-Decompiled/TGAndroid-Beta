package defpackage;
public final class g03 {
    public static final g03 a;
    public static final g03 b;
    public static final g03 c;
    public static final g03 d;
    public static final g03 e;
    public static final g03[] f;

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
        f = new g03[]{r0, r1, r3, r5, r7};
    }

    public static g03 valueOf(String str) {
        return (g03) Enum.valueOf(g03.class, str);
    }

    public static g03[] values() {
        return (g03[]) f.clone();
    }
}
