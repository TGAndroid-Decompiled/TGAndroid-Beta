package defpackage;
public final class qod {
    public static final qod a;
    public static final qod b;
    public static final qod c;
    public static final qod d;
    public static final qod e;
    public static final qod f;
    public static final qod h;
    public static final qod n;
    public static final qod r;
    public static final qod[] s;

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
        q71 q71Var = q71.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new qod[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static qod valueOf(String str) {
        return (qod) Enum.valueOf(qod.class, str);
    }

    public static qod[] values() {
        return (qod[]) s.clone();
    }
}
