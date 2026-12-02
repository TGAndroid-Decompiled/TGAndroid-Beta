package defpackage;
public final class u9d {
    public static final u9d a;
    public static final u9d b;
    public static final u9d c;
    public static final u9d d;
    public static final u9d e;
    public static final u9d f;
    public static final u9d h;
    public static final u9d n;
    public static final u9d r;
    public static final u9d[] s;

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
        s = new u9d[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static u9d valueOf(String str) {
        return (u9d) Enum.valueOf(u9d.class, str);
    }

    public static u9d[] values() {
        return (u9d[]) s.clone();
    }
}
