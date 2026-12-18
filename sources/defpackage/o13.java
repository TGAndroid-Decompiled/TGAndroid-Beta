package defpackage;
public final class o13 {
    public static final o13 a;
    public static final o13 b;
    public static final o13 c;
    public static final o13 d;
    public static final o13 e;
    public static final o13[] f;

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
        f = new o13[]{r0, r1, r3, r5, r7};
    }

    public static o13 valueOf(String str) {
        return (o13) Enum.valueOf(o13.class, str);
    }

    public static o13[] values() {
        return (o13[]) f.clone();
    }
}
