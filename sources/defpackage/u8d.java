package defpackage;
public final class u8d {
    public static final u8d a;
    public static final u8d b;
    public static final u8d c;
    public static final u8d d;
    public static final u8d e;
    public static final u8d f;
    public static final u8d h;
    public static final u8d n;
    public static final u8d r;
    public static final u8d[] s;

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
        z51 z51Var = z51.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new u8d[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static u8d valueOf(String str) {
        return (u8d) Enum.valueOf(u8d.class, str);
    }

    public static u8d[] values() {
        return (u8d[]) s.clone();
    }
}
