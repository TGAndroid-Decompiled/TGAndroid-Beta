package defpackage;
public final class hcd {
    public static final hcd a;
    public static final hcd b;
    public static final hcd c;
    public static final hcd d;
    public static final hcd e;
    public static final hcd f;
    public static final hcd h;
    public static final hcd n;
    public static final hcd r;
    public static final hcd[] s;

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
        s = new hcd[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static hcd valueOf(String str) {
        return (hcd) Enum.valueOf(hcd.class, str);
    }

    public static hcd[] values() {
        return (hcd[]) s.clone();
    }
}
