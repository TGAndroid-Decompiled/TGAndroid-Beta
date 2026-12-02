package defpackage;
public final class pz2 {
    public static final pz2 a;
    public static final pz2 b;
    public static final pz2 c;
    public static final pz2 d;
    public static final pz2 e;
    public static final pz2[] f;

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
        f = new pz2[]{r0, r1, r3, r5, r7};
    }

    public static pz2 valueOf(String str) {
        return (pz2) Enum.valueOf(pz2.class, str);
    }

    public static pz2[] values() {
        return (pz2[]) f.clone();
    }
}
