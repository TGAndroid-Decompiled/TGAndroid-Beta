package defpackage;
public final class j03 {
    public static final j03 a;
    public static final j03 b;
    public static final j03 c;
    public static final j03 d;
    public static final j03 e;
    public static final j03[] f;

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
        f = new j03[]{r0, r1, r3, r5, r7};
    }

    public static j03 valueOf(String str) {
        return (j03) Enum.valueOf(j03.class, str);
    }

    public static j03[] values() {
        return (j03[]) f.clone();
    }
}
