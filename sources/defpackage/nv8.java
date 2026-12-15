package defpackage;
public final class nv8 {
    public static final nv8 a;
    public static final nv8 b;
    public static final nv8 c;
    public static final nv8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new nv8[]{r0, r1, r3};
    }

    public static nv8 valueOf(String str) {
        return (nv8) Enum.valueOf(nv8.class, str);
    }

    public static nv8[] values() {
        return (nv8[]) d.clone();
    }
}
