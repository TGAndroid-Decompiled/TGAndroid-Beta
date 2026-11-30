package defpackage;
public final class ug9 {
    public static final ug9 a;
    public static final ug9 b;
    public static final ug9 c;
    public static final ug9[] d;

    static {
        ?? r0 = new Enum("BY_PRICE", 0);
        a = r0;
        ?? r1 = new Enum("BY_DATE", 1);
        b = r1;
        ?? r3 = new Enum("BY_NUMBER", 2);
        c = r3;
        d = new ug9[]{r0, r1, r3};
    }

    public static ug9 valueOf(String str) {
        return (ug9) Enum.valueOf(ug9.class, str);
    }

    public static ug9[] values() {
        return (ug9[]) d.clone();
    }
}
