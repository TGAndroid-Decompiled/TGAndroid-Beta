package defpackage;
public final class ita {
    public static final ita a;
    public static final ita b;
    public static final ita[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new ita[]{r0, r1};
    }

    public static ita valueOf(String str) {
        return (ita) Enum.valueOf(ita.class, str);
    }

    public static ita[] values() {
        return (ita[]) c.clone();
    }
}
