package defpackage;
public final class dwf {
    public static final dwf a;
    public static final dwf[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new dwf[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static dwf[] values() {
        return (dwf[]) b.clone();
    }
}
