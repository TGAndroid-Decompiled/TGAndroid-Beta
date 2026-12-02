package defpackage;
public final class b40 {
    public static final b40 a;
    public static final b40 b;
    public static final b40[] c;

    static {
        ?? r0 = new Enum("DISABLED", 0);
        a = r0;
        ?? r1 = new Enum("RNNOISE", 1);
        b = r1;
        c = new b40[]{r0, r1};
    }

    public static b40 valueOf(String str) {
        return (b40) Enum.valueOf(b40.class, str);
    }

    public static b40[] values() {
        return (b40[]) c.clone();
    }
}
