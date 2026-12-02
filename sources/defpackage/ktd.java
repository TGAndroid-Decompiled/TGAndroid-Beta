package defpackage;
public final class ktd {
    public static final ktd a;
    public static final ktd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ktd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ktd[] values() {
        return (ktd[]) b.clone();
    }
}
