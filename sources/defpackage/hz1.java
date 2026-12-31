package defpackage;
public final class hz1 {
    public static final hz1 a;
    public static final hz1 b;
    public static final hz1 c;
    public static final hz1 d;
    public static final hz1 e;
    public static final hz1 f;
    public static final hz1[] h;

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
        h = new hz1[]{r0, r1, r3, r5, r7, r9};
    }

    public static hz1 valueOf(String str) {
        return (hz1) Enum.valueOf(hz1.class, str);
    }

    public static hz1[] values() {
        return (hz1[]) h.clone();
    }
}
