package defpackage;
public final class h02 {
    public static final h02 a;
    public static final h02 b;
    public static final h02 c;
    public static final h02 d;
    public static final h02 e;
    public static final h02 f;
    public static final h02[] h;

    static {
        ?? r0 = new Enum("VOICE", 0);
        a = r0;
        ?? r1 = new Enum("VIDEO", 1);
        b = r1;
        ?? r3 = new Enum("STICKER", 2);
        c = r3;
        ?? r5 = new Enum("KEYBOARD", 3);
        d = r5;
        ?? r7 = new Enum("SMILE", 4);
        e = r7;
        ?? r9 = new Enum("GIF", 5);
        f = r9;
        h = new h02[]{r0, r1, r3, r5, r7, r9};
    }

    public static h02 valueOf(String str) {
        return (h02) Enum.valueOf(h02.class, str);
    }

    public static h02[] values() {
        return (h02[]) h.clone();
    }
}
