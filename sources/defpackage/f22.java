package defpackage;
public final class f22 {
    public static final f22 a;
    public static final f22 b;
    public static final f22 c;
    public static final f22 d;
    public static final f22 e;
    public static final f22 f;
    public static final f22[] h;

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
        h = new f22[]{r0, r1, r3, r5, r7, r9};
    }

    public static f22 valueOf(String str) {
        return (f22) Enum.valueOf(f22.class, str);
    }

    public static f22[] values() {
        return (f22[]) h.clone();
    }
}
