package defpackage;
public final class ay2 {
    public static final ay2 a;
    public static final ay2 b;
    public static final ay2 c;
    public static final ay2 d;
    public static final ay2 e;
    public static final ay2[] f;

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
        f = new ay2[]{r0, r1, r3, r5, r7};
    }

    public static ay2 valueOf(String str) {
        return (ay2) Enum.valueOf(ay2.class, str);
    }

    public static ay2[] values() {
        return (ay2[]) f.clone();
    }
}
