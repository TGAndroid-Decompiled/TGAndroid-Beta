package defpackage;
public final class c40 {
    public static final c40 a;
    public static final c40 b;
    public static final c40[] c;

    static {
        ?? r0 = new Enum("DISABLED", 0);
        a = r0;
        ?? r1 = new Enum("RNNOISE", 1);
        b = r1;
        c = new c40[]{r0, r1};
    }

    public static c40 valueOf(String str) {
        return (c40) Enum.valueOf(c40.class, str);
    }

    public static c40[] values() {
        return (c40[]) c.clone();
    }
}
