package defpackage;
public final class ibd {
    public static final ibd a;
    public static final ibd b;
    public static final ibd c;
    public static final ibd d;
    public static final ibd e;
    public static final ibd f;
    public static final ibd h;
    public static final ibd n;
    public static final ibd r;
    public static final ibd[] s;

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
        m61 m61Var = m61.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new ibd[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static ibd valueOf(String str) {
        return (ibd) Enum.valueOf(ibd.class, str);
    }

    public static ibd[] values() {
        return (ibd[]) s.clone();
    }
}
