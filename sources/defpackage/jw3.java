package defpackage;
public final class jw3 {
    public static final jw3 a;
    public static final jw3 b;
    public static final jw3 c;
    public static final jw3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new jw3[]{r0, r1, r3};
    }

    public static jw3 valueOf(String str) {
        return (jw3) Enum.valueOf(jw3.class, str);
    }

    public static jw3[] values() {
        return (jw3[]) d.clone();
    }
}
