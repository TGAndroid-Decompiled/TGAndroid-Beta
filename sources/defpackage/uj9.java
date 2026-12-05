package defpackage;
public final class uj9 {
    public static final uj9 a;
    public static final uj9 b;
    public static final uj9 c;
    public static final uj9[] d;

    static {
        ?? r0 = new Enum("BY_PRICE", 0);
        a = r0;
        ?? r1 = new Enum("BY_DATE", 1);
        b = r1;
        ?? r3 = new Enum("BY_NUMBER", 2);
        c = r3;
        d = new uj9[]{r0, r1, r3};
    }

    public static uj9 valueOf(String str) {
        return (uj9) Enum.valueOf(uj9.class, str);
    }

    public static uj9[] values() {
        return (uj9[]) d.clone();
    }
}
