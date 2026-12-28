package defpackage;
public final class ode {
    public static final ode a;
    public static final ode b;
    public static final ode c;
    public static final ode[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new ode[]{r0, r1, r3};
    }

    public static ode valueOf(String str) {
        return (ode) Enum.valueOf(ode.class, str);
    }

    public static ode[] values() {
        return (ode[]) d.clone();
    }
}
