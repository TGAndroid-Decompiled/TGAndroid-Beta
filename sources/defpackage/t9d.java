package defpackage;
public final class t9d {
    public static final t9d a;
    public static final t9d b;
    public static final t9d c;
    public static final t9d d;
    public static final t9d e;
    public static final t9d f;
    public static final t9d h;
    public static final t9d n;
    public static final t9d r;
    public static final t9d[] s;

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
        l61 l61Var = l61.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new t9d[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static t9d valueOf(String str) {
        return (t9d) Enum.valueOf(t9d.class, str);
    }

    public static t9d[] values() {
        return (t9d[]) s.clone();
    }
}
