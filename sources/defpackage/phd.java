package defpackage;
public final class phd {
    public static final phd a;
    public static final phd b;
    public static final phd c;
    public static final phd d;
    public static final phd e;
    public static final phd f;
    public static final phd h;
    public static final phd n;
    public static final phd r;
    public static final phd[] s;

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
        w61 w61Var = w61.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new phd[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static phd valueOf(String str) {
        return (phd) Enum.valueOf(phd.class, str);
    }

    public static phd[] values() {
        return (phd[]) s.clone();
    }
}
