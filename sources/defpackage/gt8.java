package defpackage;
public final class gt8 {
    public static final gt8 a;
    public static final gt8 b;
    public static final gt8 c;
    public static final gt8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new gt8[]{r0, r1, r3};
    }

    public static gt8 valueOf(String str) {
        return (gt8) Enum.valueOf(gt8.class, str);
    }

    public static gt8[] values() {
        return (gt8[]) d.clone();
    }
}
