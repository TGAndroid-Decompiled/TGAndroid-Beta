package defpackage;
public final class nze {
    public static final nze a;
    public static final nze b;
    public static final nze c;
    public static final nze[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new nze[]{r0, r1, r3};
    }

    public static nze valueOf(String str) {
        return (nze) Enum.valueOf(nze.class, str);
    }

    public static nze[] values() {
        return (nze[]) d.clone();
    }
}
