package defpackage;
public final class cva {
    public static final cva a;
    public static final cva b;
    public static final cva[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new cva[]{r0, r1};
    }

    public static cva valueOf(String str) {
        return (cva) Enum.valueOf(cva.class, str);
    }

    public static cva[] values() {
        return (cva[]) c.clone();
    }
}
