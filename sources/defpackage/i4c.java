package defpackage;
public final class i4c {
    public static final i4c a;
    public static final i4c b;
    public static final i4c c;
    public static final i4c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new i4c[]{r0, r1, r3};
    }

    public static i4c valueOf(String str) {
        return (i4c) Enum.valueOf(i4c.class, str);
    }

    public static i4c[] values() {
        return (i4c[]) d.clone();
    }
}
