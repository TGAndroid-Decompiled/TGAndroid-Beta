package defpackage;
public final class q7d {
    public static final q7d a;
    public static final q7d b;
    public static final q7d c;
    public static final q7d d;
    public static final q7d e;
    public static final q7d f;
    public static final q7d h;
    public static final q7d n;
    public static final q7d r;
    public static final q7d[] s;

    static {
        ?? r0 = new Enum("INT", 0);
        a = r0;
        ?? r1 = new Enum("LONG", 1);
        b = r1;
        ?? r3 = new Enum("FLOAT", 2);
        c = r3;
        ?? r5 = new Enum("DOUBLE", 3);
        d = r5;
        ?? r7 = new Enum("BOOLEAN", 4);
        e = r7;
        ?? r9 = new Enum("STRING", 5);
        f = r9;
        o51 o51Var = o51.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new q7d[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static q7d valueOf(String str) {
        return (q7d) Enum.valueOf(q7d.class, str);
    }

    public static q7d[] values() {
        return (q7d[]) s.clone();
    }
}
