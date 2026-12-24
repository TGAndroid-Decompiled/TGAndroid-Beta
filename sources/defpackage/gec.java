package defpackage;
public final class gec {
    public static final gec a;
    public static final gec b;
    public static final gec c;
    public static final gec[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new gec[]{r0, r1, r3};
    }

    public static gec valueOf(String str) {
        return (gec) Enum.valueOf(gec.class, str);
    }

    public static gec[] values() {
        return (gec[]) d.clone();
    }
}
