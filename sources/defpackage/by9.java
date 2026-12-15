package defpackage;
public final class by9 {
    public static final by9 a;
    public static final by9 b;
    public static final by9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new by9[]{r0, r1};
    }

    public static by9 valueOf(String str) {
        return (by9) Enum.valueOf(by9.class, str);
    }

    public static by9[] values() {
        return (by9[]) c.clone();
    }
}
