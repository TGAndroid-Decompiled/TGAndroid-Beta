package defpackage;
public final class d39 {
    public static final d39 a;
    public static final d39[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new d39[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static d39 valueOf(String str) {
        return (d39) Enum.valueOf(d39.class, str);
    }

    public static d39[] values() {
        return (d39[]) b.clone();
    }
}
