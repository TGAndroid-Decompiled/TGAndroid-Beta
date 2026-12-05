package defpackage;
public final class t8c {
    public static final t8c a;
    public static final t8c b;
    public static final t8c c;
    public static final t8c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new t8c[]{r0, r1, r3};
    }

    public static t8c valueOf(String str) {
        return (t8c) Enum.valueOf(t8c.class, str);
    }

    public static t8c[] values() {
        return (t8c[]) d.clone();
    }
}
