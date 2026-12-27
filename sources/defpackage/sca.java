package defpackage;
public final class sca {
    public static final sca a;
    public static final sca b;
    public static final sca[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new sca[]{r0, r1};
    }

    public static sca valueOf(String str) {
        return (sca) Enum.valueOf(sca.class, str);
    }

    public static sca[] values() {
        return (sca[]) c.clone();
    }
}
