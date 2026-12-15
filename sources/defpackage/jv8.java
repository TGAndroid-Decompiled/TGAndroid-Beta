package defpackage;
public final class jv8 {
    public static final jv8 a;
    public static final jv8 b;
    public static final jv8 c;
    public static final jv8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new jv8[]{r0, r1, r3};
    }

    public static jv8 valueOf(String str) {
        return (jv8) Enum.valueOf(jv8.class, str);
    }

    public static jv8[] values() {
        return (jv8[]) d.clone();
    }
}
