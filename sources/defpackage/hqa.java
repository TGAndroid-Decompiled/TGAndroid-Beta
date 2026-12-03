package defpackage;
public final class hqa {
    public static final hqa a;
    public static final hqa b;
    public static final hqa[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new hqa[]{r0, r1};
    }

    public static hqa valueOf(String str) {
        return (hqa) Enum.valueOf(hqa.class, str);
    }

    public static hqa[] values() {
        return (hqa[]) c.clone();
    }
}
