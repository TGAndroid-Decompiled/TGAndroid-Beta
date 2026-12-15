package defpackage;
public final class hw3 {
    public static final hw3 a;
    public static final hw3 b;
    public static final hw3 c;
    public static final hw3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new hw3[]{r0, r1, r3};
    }

    public static hw3 valueOf(String str) {
        return (hw3) Enum.valueOf(hw3.class, str);
    }

    public static hw3[] values() {
        return (hw3[]) d.clone();
    }
}
