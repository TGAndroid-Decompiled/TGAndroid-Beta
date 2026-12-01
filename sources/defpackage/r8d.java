package defpackage;
public final class r8d {
    public static final r8d a;
    public static final r8d b;
    public static final r8d c;
    public static final r8d d;
    public static final r8d e;
    public static final r8d f;
    public static final r8d h;
    public static final r8d n;
    public static final r8d r;
    public static final r8d[] s;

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
        s = new r8d[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static r8d valueOf(String str) {
        return (r8d) Enum.valueOf(r8d.class, str);
    }

    public static r8d[] values() {
        return (r8d[]) s.clone();
    }
}
