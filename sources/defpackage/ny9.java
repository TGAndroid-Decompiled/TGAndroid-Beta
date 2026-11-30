package defpackage;
public final class ny9 {
    public static final ny9 a;
    public static final ny9 b;
    public static final ny9[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new ny9[]{r0, r1};
    }

    public static ny9 valueOf(String str) {
        return (ny9) Enum.valueOf(ny9.class, str);
    }

    public static ny9[] values() {
        return (ny9[]) c.clone();
    }
}
