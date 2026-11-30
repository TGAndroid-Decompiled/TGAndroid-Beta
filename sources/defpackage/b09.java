package defpackage;
public final class b09 {
    public static final b09 a;
    public static final b09[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new b09[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static b09 valueOf(String str) {
        return (b09) Enum.valueOf(b09.class, str);
    }

    public static b09[] values() {
        return (b09[]) b.clone();
    }
}
