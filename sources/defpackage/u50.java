package defpackage;
public final class u50 {
    public static final u50 a;
    public static final u50 b;
    public static final u50[] c;

    static {
        ?? r0 = new Enum("DISABLED", 0);
        a = r0;
        ?? r1 = new Enum("RNNOISE", 1);
        b = r1;
        c = new u50[]{r0, r1};
    }

    public static u50 valueOf(String str) {
        return (u50) Enum.valueOf(u50.class, str);
    }

    public static u50[] values() {
        return (u50[]) c.clone();
    }
}
