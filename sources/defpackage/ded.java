package defpackage;
public final class ded {
    public static final ded a;
    public static final ded b;
    public static final ded c;
    public static final ded d;
    public static final ded e;
    public static final ded f;
    public static final ded h;
    public static final ded n;
    public static final ded r;
    public static final ded[] s;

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
        s = new ded[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static ded valueOf(String str) {
        return (ded) Enum.valueOf(ded.class, str);
    }

    public static ded[] values() {
        return (ded[]) s.clone();
    }
}
