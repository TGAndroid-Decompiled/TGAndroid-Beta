package defpackage;
public final class vh9 {
    public static final vh9 a;
    public static final vh9 b;
    public static final vh9 c;
    public static final vh9[] d;

    static {
        ?? r0 = new Enum("BY_PRICE", 0);
        a = r0;
        ?? r1 = new Enum("BY_DATE", 1);
        b = r1;
        ?? r3 = new Enum("BY_NUMBER", 2);
        c = r3;
        d = new vh9[]{r0, r1, r3};
    }

    public static vh9 valueOf(String str) {
        return (vh9) Enum.valueOf(vh9.class, str);
    }

    public static vh9[] values() {
        return (vh9[]) d.clone();
    }
}
