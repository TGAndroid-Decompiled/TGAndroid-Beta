package defpackage;
public final class ora {
    public static final ora a;
    public static final ora b;
    public static final ora[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new ora[]{r0, r1};
    }

    public static ora valueOf(String str) {
        return (ora) Enum.valueOf(ora.class, str);
    }

    public static ora[] values() {
        return (ora[]) c.clone();
    }
}
