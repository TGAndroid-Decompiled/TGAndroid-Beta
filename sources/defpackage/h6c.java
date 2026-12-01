package defpackage;
public final class h6c {
    public static final h6c a;
    public static final h6c b;
    public static final h6c c;
    public static final h6c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new h6c[]{r0, r1, r3};
    }

    public static h6c valueOf(String str) {
        return (h6c) Enum.valueOf(h6c.class, str);
    }

    public static h6c[] values() {
        return (h6c[]) d.clone();
    }
}
