package defpackage;
public final class goa {
    public static final goa a;
    public static final goa b;
    public static final goa[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new goa[]{r0, r1};
    }

    public static goa valueOf(String str) {
        return (goa) Enum.valueOf(goa.class, str);
    }

    public static goa[] values() {
        return (goa[]) c.clone();
    }
}
