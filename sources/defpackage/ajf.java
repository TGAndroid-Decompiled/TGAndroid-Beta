package defpackage;
public final class ajf {
    public static final ajf a;
    public static final ajf[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ajf[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ajf[] values() {
        return (ajf[]) b.clone();
    }
}
