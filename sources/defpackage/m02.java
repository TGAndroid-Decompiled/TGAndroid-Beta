package defpackage;
public final class m02 {
    public static final m02 a;
    public static final m02 b;
    public static final m02 c;
    public static final m02 d;
    public static final m02 e;
    public static final m02 f;
    public static final m02[] h;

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
        h = new m02[]{r0, r1, r3, r5, r7, r9};
    }

    public static m02 valueOf(String str) {
        return (m02) Enum.valueOf(m02.class, str);
    }

    public static m02[] values() {
        return (m02[]) h.clone();
    }
}
