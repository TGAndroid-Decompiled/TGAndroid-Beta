package defpackage;
public final class spa {
    public static final spa a;
    public static final spa b;
    public static final spa[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new spa[]{r0, r1};
    }

    public static spa valueOf(String str) {
        return (spa) Enum.valueOf(spa.class, str);
    }

    public static spa[] values() {
        return (spa[]) c.clone();
    }
}
