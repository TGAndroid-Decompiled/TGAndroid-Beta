package defpackage;
public final class i02 {
    public static final i02 a;
    public static final i02 b;
    public static final i02 c;
    public static final i02 d;
    public static final i02 e;
    public static final i02 f;
    public static final i02[] h;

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
        h = new i02[]{r0, r1, r3, r5, r7, r9};
    }

    public static i02 valueOf(String str) {
        return (i02) Enum.valueOf(i02.class, str);
    }

    public static i02[] values() {
        return (i02[]) h.clone();
    }
}
