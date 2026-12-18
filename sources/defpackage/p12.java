package defpackage;
public final class p12 {
    public static final p12 a;
    public static final p12 b;
    public static final p12 c;
    public static final p12 d;
    public static final p12 e;
    public static final p12 f;
    public static final p12[] h;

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
        h = new p12[]{r0, r1, r3, r5, r7, r9};
    }

    public static p12 valueOf(String str) {
        return (p12) Enum.valueOf(p12.class, str);
    }

    public static p12[] values() {
        return (p12[]) h.clone();
    }
}
