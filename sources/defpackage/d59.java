package defpackage;
public final class d59 {
    public static final d59 a;
    public static final d59[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new d59[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static d59 valueOf(String str) {
        return (d59) Enum.valueOf(d59.class, str);
    }

    public static d59[] values() {
        return (d59[]) b.clone();
    }
}
