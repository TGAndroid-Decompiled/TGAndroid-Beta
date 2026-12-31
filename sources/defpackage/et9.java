package defpackage;
public final class et9 {
    public static final et9 a;
    public static final et9 b;
    public static final et9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new et9[]{r0, r1};
    }

    public static et9 valueOf(String str) {
        return (et9) Enum.valueOf(et9.class, str);
    }

    public static et9[] values() {
        return (et9[]) c.clone();
    }
}
