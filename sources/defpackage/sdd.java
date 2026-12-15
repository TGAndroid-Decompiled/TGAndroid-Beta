package defpackage;
public final class sdd {
    public static final sdd a;
    public static final sdd b;
    public static final sdd c;
    public static final sdd d;
    public static final sdd e;
    public static final sdd f;
    public static final sdd h;
    public static final sdd n;
    public static final sdd r;
    public static final sdd[] s;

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
        z61 z61Var = z61.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new sdd[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static sdd valueOf(String str) {
        return (sdd) Enum.valueOf(sdd.class, str);
    }

    public static sdd[] values() {
        return (sdd[]) s.clone();
    }
}
