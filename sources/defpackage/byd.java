package defpackage;
public final class byd {
    public static final byd a;
    public static final byd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new byd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static byd[] values() {
        return (byd[]) b.clone();
    }
}
