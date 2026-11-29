package defpackage;
public final class f02 {
    public static final f02 a;
    public static final f02 b;
    public static final f02 c;
    public static final f02 d;
    public static final f02 e;
    public static final f02 f;
    public static final f02[] h;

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
        h = new f02[]{r0, r1, r3, r5, r7, r9};
    }

    public static f02 valueOf(String str) {
        return (f02) Enum.valueOf(f02.class, str);
    }

    public static f02[] values() {
        return (f02[]) h.clone();
    }
}
