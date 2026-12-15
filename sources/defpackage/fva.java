package defpackage;
public final class fva {
    public static final fva a;
    public static final fva b;
    public static final fva[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new fva[]{r0, r1};
    }

    public static fva valueOf(String str) {
        return (fva) Enum.valueOf(fva.class, str);
    }

    public static fva[] values() {
        return (fva[]) c.clone();
    }
}
