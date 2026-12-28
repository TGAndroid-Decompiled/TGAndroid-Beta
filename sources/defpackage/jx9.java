package defpackage;
public final class jx9 {
    public static final jx9 a;
    public static final jx9 b;
    public static final jx9 c;
    public static final jx9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new jx9[]{r0, r1, r3};
    }

    public static jx9 valueOf(String str) {
        return (jx9) Enum.valueOf(jx9.class, str);
    }

    public static jx9[] values() {
        return (jx9[]) d.clone();
    }
}
