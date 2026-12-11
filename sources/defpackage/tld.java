package defpackage;
public final class tld {
    public static final tld a;
    public static final tld[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new tld[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static tld[] values() {
        return (tld[]) b.clone();
    }
}
