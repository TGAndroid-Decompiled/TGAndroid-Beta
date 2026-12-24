package defpackage;
public final class v39 {
    public static final v39 a;
    public static final v39 b;
    public static final v39 c;
    public static final v39[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new v39[]{r0, r1, r3};
    }

    public static v39 valueOf(String str) {
        return (v39) Enum.valueOf(v39.class, str);
    }

    public static v39[] values() {
        return (v39[]) d.clone();
    }
}
