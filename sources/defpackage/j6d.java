package defpackage;
public final class j6d {
    public static final j6d a;
    public static final j6d b;
    public static final j6d c;
    public static final j6d d;
    public static final j6d e;
    public static final j6d f;
    public static final j6d h;
    public static final j6d n;
    public static final j6d r;
    public static final j6d[] s;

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
        n61 n61Var = n61.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new j6d[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static j6d valueOf(String str) {
        return (j6d) Enum.valueOf(j6d.class, str);
    }

    public static j6d[] values() {
        return (j6d[]) s.clone();
    }
}
