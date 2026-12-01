package defpackage;
public final class hr8 {
    public static final hr8 a;
    public static final hr8 b;
    public static final hr8 c;
    public static final hr8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new hr8[]{r0, r1, r3};
    }

    public static hr8 valueOf(String str) {
        return (hr8) Enum.valueOf(hr8.class, str);
    }

    public static hr8[] values() {
        return (hr8[]) d.clone();
    }
}
