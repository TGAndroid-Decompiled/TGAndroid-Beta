package defpackage;
public final class n02 {
    public static final n02 a;
    public static final n02 b;
    public static final n02 c;
    public static final n02 d;
    public static final n02 e;
    public static final n02 f;
    public static final n02[] h;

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
        h = new n02[]{r0, r1, r3, r5, r7, r9};
    }

    public static n02 valueOf(String str) {
        return (n02) Enum.valueOf(n02.class, str);
    }

    public static n02[] values() {
        return (n02[]) h.clone();
    }
}
