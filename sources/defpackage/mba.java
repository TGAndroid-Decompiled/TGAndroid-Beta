package defpackage;
public final class mba {
    public static final mba a;
    public static final mba b;
    public static final mba[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new mba[]{r0, r1};
    }

    public static mba valueOf(String str) {
        return (mba) Enum.valueOf(mba.class, str);
    }

    public static mba[] values() {
        return (mba[]) c.clone();
    }
}
