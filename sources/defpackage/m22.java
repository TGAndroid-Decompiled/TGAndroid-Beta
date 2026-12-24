package defpackage;
public final class m22 {
    public static final m22 a;
    public static final m22 b;
    public static final m22 c;
    public static final m22 d;
    public static final m22 e;
    public static final m22 f;
    public static final m22[] h;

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
        h = new m22[]{r0, r1, r3, r5, r7, r9};
    }

    public static m22 valueOf(String str) {
        return (m22) Enum.valueOf(m22.class, str);
    }

    public static m22[] values() {
        return (m22[]) h.clone();
    }
}
