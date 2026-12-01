package defpackage;
public final class v8d {
    public static final v8d a;
    public static final v8d b;
    public static final v8d c;
    public static final v8d d;
    public static final v8d e;
    public static final v8d f;
    public static final v8d h;
    public static final v8d n;
    public static final v8d r;
    public static final v8d[] s;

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
        s = new v8d[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static v8d valueOf(String str) {
        return (v8d) Enum.valueOf(v8d.class, str);
    }

    public static v8d[] values() {
        return (v8d[]) s.clone();
    }
}
