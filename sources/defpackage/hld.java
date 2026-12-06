package defpackage;
public final class hld {
    public static final hld a;
    public static final hld[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new hld[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static hld[] values() {
        return (hld[]) b.clone();
    }
}
