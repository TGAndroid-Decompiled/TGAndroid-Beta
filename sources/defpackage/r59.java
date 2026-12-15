package defpackage;
public final class r59 {
    public static final r59 a;
    public static final r59[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new r59[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static r59 valueOf(String str) {
        return (r59) Enum.valueOf(r59.class, str);
    }

    public static r59[] values() {
        return (r59[]) b.clone();
    }
}
