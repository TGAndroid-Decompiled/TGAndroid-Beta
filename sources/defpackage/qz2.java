package defpackage;
public final class qz2 {
    public static final qz2 a;
    public static final qz2 b;
    public static final qz2 c;
    public static final qz2 d;
    public static final qz2 e;
    public static final qz2[] f;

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
        f = new qz2[]{r0, r1, r3, r5, r7};
    }

    public static qz2 valueOf(String str) {
        return (qz2) Enum.valueOf(qz2.class, str);
    }

    public static qz2[] values() {
        return (qz2[]) f.clone();
    }
}
