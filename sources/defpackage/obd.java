package defpackage;
public final class obd {
    public static final obd a;
    public static final obd b;
    public static final obd c;
    public static final obd d;
    public static final obd e;
    public static final obd f;
    public static final obd h;
    public static final obd n;
    public static final obd r;
    public static final obd[] s;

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
        r61 r61Var = r61.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new obd[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static obd valueOf(String str) {
        return (obd) Enum.valueOf(obd.class, str);
    }

    public static obd[] values() {
        return (obd[]) s.clone();
    }
}
