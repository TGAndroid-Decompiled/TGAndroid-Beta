package defpackage;
public final class ota {
    public static final ota a;
    public static final ota b;
    public static final ota[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new ota[]{r0, r1};
    }

    public static ota valueOf(String str) {
        return (ota) Enum.valueOf(ota.class, str);
    }

    public static ota[] values() {
        return (ota[]) c.clone();
    }
}
