package defpackage;
public final class dp8 {
    public static final dp8 a;
    public static final dp8 b;
    public static final dp8 c;
    public static final dp8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new dp8[]{r0, r1, r3};
    }

    public static dp8 valueOf(String str) {
        return (dp8) Enum.valueOf(dp8.class, str);
    }

    public static dp8[] values() {
        return (dp8[]) d.clone();
    }
}
