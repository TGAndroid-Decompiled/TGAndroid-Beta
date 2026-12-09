package defpackage;
public final class su8 {
    public static final su8 a;
    public static final su8 b;
    public static final su8 c;
    public static final su8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new su8[]{r0, r1, r3};
    }

    public static su8 valueOf(String str) {
        return (su8) Enum.valueOf(su8.class, str);
    }

    public static su8[] values() {
        return (su8[]) d.clone();
    }
}
