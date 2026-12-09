package defpackage;
public final class t9c {
    public static final t9c a;
    public static final t9c b;
    public static final t9c c;
    public static final t9c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new t9c[]{r0, r1, r3};
    }

    public static t9c valueOf(String str) {
        return (t9c) Enum.valueOf(t9c.class, str);
    }

    public static t9c[] values() {
        return (t9c[]) d.clone();
    }
}
