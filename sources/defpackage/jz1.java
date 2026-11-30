package defpackage;
public final class jz1 {
    public static final jz1 a;
    public static final jz1 b;
    public static final jz1 c;
    public static final jz1 d;
    public static final jz1 e;
    public static final jz1 f;
    public static final jz1[] h;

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
        h = new jz1[]{r0, r1, r3, r5, r7, r9};
    }

    public static jz1 valueOf(String str) {
        return (jz1) Enum.valueOf(jz1.class, str);
    }

    public static jz1[] values() {
        return (jz1[]) h.clone();
    }
}
