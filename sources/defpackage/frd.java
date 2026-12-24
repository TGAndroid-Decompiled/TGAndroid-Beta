package defpackage;
public final class frd {
    public static final frd a;
    public static final frd b;
    public static final frd c;
    public static final frd d;
    public static final frd e;
    public static final frd f;
    public static final frd h;
    public static final frd n;
    public static final frd r;
    public static final frd[] s;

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
        q81 q81Var = q81.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new frd[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static frd valueOf(String str) {
        return (frd) Enum.valueOf(frd.class, str);
    }

    public static frd[] values() {
        return (frd[]) s.clone();
    }
}
