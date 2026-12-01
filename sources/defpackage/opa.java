package defpackage;
public final class opa {
    public static final opa a;
    public static final opa b;
    public static final opa[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new opa[]{r0, r1};
    }

    public static opa valueOf(String str) {
        return (opa) Enum.valueOf(opa.class, str);
    }

    public static opa[] values() {
        return (opa[]) c.clone();
    }
}
