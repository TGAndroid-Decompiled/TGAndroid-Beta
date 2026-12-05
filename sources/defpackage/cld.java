package defpackage;
public final class cld {
    public static final cld a;
    public static final cld[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new cld[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static cld[] values() {
        return (cld[]) b.clone();
    }
}
