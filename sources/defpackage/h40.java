package defpackage;
public final class h40 {
    public static final h40 a;
    public static final h40 b;
    public static final h40[] c;

    static {
        ?? r0 = new Enum("DISABLED", 0);
        a = r0;
        ?? r1 = new Enum("RNNOISE", 1);
        b = r1;
        c = new h40[]{r0, r1};
    }

    public static h40 valueOf(String str) {
        return (h40) Enum.valueOf(h40.class, str);
    }

    public static h40[] values() {
        return (h40[]) c.clone();
    }
}
