package defpackage;
public final class a50 {
    public static final a50 a;
    public static final a50 b;
    public static final a50[] c;

    static {
        ?? r0 = new Enum("DISABLED", 0);
        a = r0;
        ?? r1 = new Enum("RNNOISE", 1);
        b = r1;
        c = new a50[]{r0, r1};
    }

    public static a50 valueOf(String str) {
        return (a50) Enum.valueOf(a50.class, str);
    }

    public static a50[] values() {
        return (a50[]) c.clone();
    }
}
