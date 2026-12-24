package defpackage;
public final class exa {
    public static final exa a;
    public static final exa b;
    public static final exa[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new exa[]{r0, r1};
    }

    public static exa valueOf(String str) {
        return (exa) Enum.valueOf(exa.class, str);
    }

    public static exa[] values() {
        return (exa[]) c.clone();
    }
}
