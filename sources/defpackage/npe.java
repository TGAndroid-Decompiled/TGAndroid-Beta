package defpackage;
public final class npe {
    public static final npe a;
    public static final npe b;
    public static final npe c;
    public static final npe[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new npe[]{r0, r1, r3};
    }

    public static npe valueOf(String str) {
        return (npe) Enum.valueOf(npe.class, str);
    }

    public static npe[] values() {
        return (npe[]) d.clone();
    }
}
