package defpackage;
public final class rv9 {
    public static final rv9 a;
    public static final rv9 b;
    public static final rv9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new rv9[]{r0, r1};
    }

    public static rv9 valueOf(String str) {
        return (rv9) Enum.valueOf(rv9.class, str);
    }

    public static rv9[] values() {
        return (rv9[]) c.clone();
    }
}
