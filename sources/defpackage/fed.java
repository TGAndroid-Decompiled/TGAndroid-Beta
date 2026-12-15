package defpackage;
public final class fed {
    public static final fed a;
    public static final fed b;
    public static final fed c;
    public static final fed d;
    public static final fed e;
    public static final fed f;
    public static final fed h;
    public static final fed n;
    public static final fed r;
    public static final fed[] s;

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
        s = new fed[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static fed valueOf(String str) {
        return (fed) Enum.valueOf(fed.class, str);
    }

    public static fed[] values() {
        return (fed[]) s.clone();
    }
}
