package defpackage;
public final class rbc {
    public static final rbc a;
    public static final rbc b;
    public static final rbc c;
    public static final rbc[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new rbc[]{r0, r1, r3};
    }

    public static rbc valueOf(String str) {
        return (rbc) Enum.valueOf(rbc.class, str);
    }

    public static rbc[] values() {
        return (rbc[]) d.clone();
    }
}
