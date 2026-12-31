package defpackage;
public final class ecg {
    public static final ecg a;
    public static final ecg b;
    public static final ecg c;
    public static final ecg d;
    public static final ecg e;
    public static final ecg f;
    public static final ecg h;
    public static final ecg n;
    public static final ecg r;
    public static final ecg[] s;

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
        v61 v61Var = v61.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new ecg[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static ecg valueOf(String str) {
        return (ecg) Enum.valueOf(ecg.class, str);
    }

    public static ecg[] values() {
        return (ecg[]) s.clone();
    }
}
