package defpackage;
public final class uz1 {
    public static final uz1 a;
    public static final uz1 b;
    public static final uz1 c;
    public static final uz1 d;
    public static final uz1 e;
    public static final uz1 f;
    public static final uz1[] h;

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
        h = new uz1[]{r0, r1, r3, r5, r7, r9};
    }

    public static uz1 valueOf(String str) {
        return (uz1) Enum.valueOf(uz1.class, str);
    }

    public static uz1[] values() {
        return (uz1[]) h.clone();
    }
}
