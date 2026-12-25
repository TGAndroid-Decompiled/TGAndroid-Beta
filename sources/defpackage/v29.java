package defpackage;
public final class v29 {
    public static final v29 a;
    public static final v29 b;
    public static final v29 c;
    public static final v29[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new v29[]{r0, r1, r3};
    }

    public static v29 valueOf(String str) {
        return (v29) Enum.valueOf(v29.class, str);
    }

    public static v29[] values() {
        return (v29[]) d.clone();
    }
}
