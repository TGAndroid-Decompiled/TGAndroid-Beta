package defpackage;
public final class jv3 {
    public static final jv3 a;
    public static final jv3 b;
    public static final jv3 c;
    public static final jv3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new jv3[]{r0, r1, r3};
    }

    public static jv3 valueOf(String str) {
        return (jv3) Enum.valueOf(jv3.class, str);
    }

    public static jv3[] values() {
        return (jv3[]) d.clone();
    }
}
