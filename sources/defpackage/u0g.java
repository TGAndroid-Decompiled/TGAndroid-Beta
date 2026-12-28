package defpackage;
public final class u0g {
    public static final u0g a;
    public static final u0g b;
    public static final u0g c;
    public static final u0g d;
    public static final u0g e;
    public static final u0g f;
    public static final u0g h;
    public static final u0g n;
    public static final u0g r;
    public static final u0g[] s;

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
        g71 g71Var = g71.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new u0g[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static u0g valueOf(String str) {
        return (u0g) Enum.valueOf(u0g.class, str);
    }

    public static u0g[] values() {
        return (u0g[]) s.clone();
    }
}
