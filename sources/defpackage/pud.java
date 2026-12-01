package defpackage;
public final class pud {
    public static final pud a;
    public static final pud[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new pud[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static pud[] values() {
        return (pud[]) b.clone();
    }
}
