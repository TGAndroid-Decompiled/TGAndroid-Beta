package defpackage;
public final class l02 {
    public static final l02 a;
    public static final l02 b;
    public static final l02 c;
    public static final l02 d;
    public static final l02 e;
    public static final l02 f;
    public static final l02[] h;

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
        h = new l02[]{r0, r1, r3, r5, r7, r9};
    }

    public static l02 valueOf(String str) {
        return (l02) Enum.valueOf(l02.class, str);
    }

    public static l02[] values() {
        return (l02[]) h.clone();
    }
}
