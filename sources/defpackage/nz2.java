package defpackage;
public final class nz2 {
    public static final nz2 a;
    public static final nz2 b;
    public static final nz2 c;
    public static final nz2 d;
    public static final nz2 e;
    public static final nz2[] f;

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
        f = new nz2[]{r0, r1, r3, r5, r7};
    }

    public static nz2 valueOf(String str) {
        return (nz2) Enum.valueOf(nz2.class, str);
    }

    public static nz2[] values() {
        return (nz2[]) f.clone();
    }
}
