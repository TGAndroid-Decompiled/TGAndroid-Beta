package defpackage;
public final class kaf {
    public static final kaf a;
    public static final kaf b;
    public static final kaf c;
    public static final kaf d;
    public static final kaf e;
    public static final kaf f;
    public static final kaf h;
    public static final kaf n;
    public static final kaf r;
    public static final kaf[] s;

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
        k81 k81Var = k81.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new kaf[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static kaf valueOf(String str) {
        return (kaf) Enum.valueOf(kaf.class, str);
    }

    public static kaf[] values() {
        return (kaf[]) s.clone();
    }
}
