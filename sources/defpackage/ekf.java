package defpackage;
public final class ekf {
    public static final ekf a;
    public static final ekf[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ekf[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ekf[] values() {
        return (ekf[]) b.clone();
    }
}
