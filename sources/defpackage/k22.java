package defpackage;
public final class k22 {
    public static final k22 a;
    public static final k22 b;
    public static final k22 c;
    public static final k22 d;
    public static final k22 e;
    public static final k22 f;
    public static final k22[] h;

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
        h = new k22[]{r0, r1, r3, r5, r7, r9};
    }

    public static k22 valueOf(String str) {
        return (k22) Enum.valueOf(k22.class, str);
    }

    public static k22[] values() {
        return (k22[]) h.clone();
    }
}
