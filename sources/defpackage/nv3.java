package defpackage;
public final class nv3 {
    public static final nv3 a;
    public static final nv3 b;
    public static final nv3 c;
    public static final nv3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new nv3[]{r0, r1, r3};
    }

    public static nv3 valueOf(String str) {
        return (nv3) Enum.valueOf(nv3.class, str);
    }

    public static nv3[] values() {
        return (nv3[]) d.clone();
    }
}
