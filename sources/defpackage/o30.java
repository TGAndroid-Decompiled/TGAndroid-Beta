package defpackage;
public final class o30 {
    public static final o30 a;
    public static final o30 b;
    public static final o30[] c;

    static {
        ?? r0 = new Enum("DISABLED", 0);
        a = r0;
        ?? r1 = new Enum("RNNOISE", 1);
        b = r1;
        c = new o30[]{r0, r1};
    }

    public static o30 valueOf(String str) {
        return (o30) Enum.valueOf(o30.class, str);
    }

    public static o30[] values() {
        return (o30[]) c.clone();
    }
}
