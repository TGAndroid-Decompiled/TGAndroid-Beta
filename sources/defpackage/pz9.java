package defpackage;
public final class pz9 {
    public static final pz9 a;
    public static final pz9 b;
    public static final pz9[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new pz9[]{r0, r1};
    }

    public static pz9 valueOf(String str) {
        return (pz9) Enum.valueOf(pz9.class, str);
    }

    public static pz9[] values() {
        return (pz9[]) c.clone();
    }
}
