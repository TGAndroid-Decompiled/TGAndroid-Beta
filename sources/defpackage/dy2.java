package defpackage;
public final class dy2 {
    public static final dy2 a;
    public static final dy2 b;
    public static final dy2 c;
    public static final dy2 d;
    public static final dy2 e;
    public static final dy2[] f;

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
        f = new dy2[]{r0, r1, r3, r5, r7};
    }

    public static dy2 valueOf(String str) {
        return (dy2) Enum.valueOf(dy2.class, str);
    }

    public static dy2[] values() {
        return (dy2[]) f.clone();
    }
}
