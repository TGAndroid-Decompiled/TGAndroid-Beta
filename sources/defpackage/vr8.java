package defpackage;
public final class vr8 {
    public static final vr8 a;
    public static final vr8 b;
    public static final vr8 c;
    public static final vr8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new vr8[]{r0, r1, r3};
    }

    public static vr8 valueOf(String str) {
        return (vr8) Enum.valueOf(vr8.class, str);
    }

    public static vr8[] values() {
        return (vr8[]) d.clone();
    }
}
