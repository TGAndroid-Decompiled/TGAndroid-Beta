package defpackage;
public final class dk {
    public static final dk a;
    public static final dk b;
    public static final dk[] c;

    static {
        ?? r0 = new Enum("STARS", 0);
        a = r0;
        ?? r1 = new Enum("TON", 1);
        b = r1;
        c = new dk[]{r0, r1};
    }

    public static dk valueOf(String str) {
        return (dk) Enum.valueOf(dk.class, str);
    }

    public static dk[] values() {
        return (dk[]) c.clone();
    }
}
