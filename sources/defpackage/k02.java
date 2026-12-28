package defpackage;
public final class k02 {
    public static final k02 a;
    public static final k02 b;
    public static final k02 c;
    public static final k02 d;
    public static final k02 e;
    public static final k02 f;
    public static final k02[] h;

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
        h = new k02[]{r0, r1, r3, r5, r7, r9};
    }

    public static k02 valueOf(String str) {
        return (k02) Enum.valueOf(k02.class, str);
    }

    public static k02[] values() {
        return (k02[]) h.clone();
    }
}
