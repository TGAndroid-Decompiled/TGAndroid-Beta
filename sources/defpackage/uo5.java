package defpackage;
public final class uo5 {
    public static final uo5 a;
    public static final uo5 b;
    public static final uo5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new uo5[]{r0, r1};
    }

    public static uo5 valueOf(String str) {
        return (uo5) Enum.valueOf(uo5.class, str);
    }

    public static uo5[] values() {
        return (uo5[]) c.clone();
    }
}
