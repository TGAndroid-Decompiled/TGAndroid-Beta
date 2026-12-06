package defpackage;
public final class uz2 {
    public static final uz2 a;
    public static final uz2 b;
    public static final uz2 c;
    public static final uz2 d;
    public static final uz2 e;
    public static final uz2[] f;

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
        f = new uz2[]{r0, r1, r3, r5, r7};
    }

    public static uz2 valueOf(String str) {
        return (uz2) Enum.valueOf(uz2.class, str);
    }

    public static uz2[] values() {
        return (uz2[]) f.clone();
    }
}
