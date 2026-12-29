package defpackage;
public final class p4g {
    public static final p4g a;
    public static final p4g b;
    public static final p4g c;
    public static final p4g d;
    public static final p4g e;
    public static final p4g f;
    public static final p4g h;
    public static final p4g n;
    public static final p4g r;
    public static final p4g[] s;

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
        h71 h71Var = h71.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new p4g[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static p4g valueOf(String str) {
        return (p4g) Enum.valueOf(p4g.class, str);
    }

    public static p4g[] values() {
        return (p4g[]) s.clone();
    }
}
