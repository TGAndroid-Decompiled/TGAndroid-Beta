package defpackage;
public final class gta {
    public static final gta a;
    public static final gta b;
    public static final gta[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new gta[]{r0, r1};
    }

    public static gta valueOf(String str) {
        return (gta) Enum.valueOf(gta.class, str);
    }

    public static gta[] values() {
        return (gta[]) c.clone();
    }
}
