package defpackage;
public final class hva {
    public static final hva a;
    public static final hva b;
    public static final hva[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new hva[]{r0, r1};
    }

    public static hva valueOf(String str) {
        return (hva) Enum.valueOf(hva.class, str);
    }

    public static hva[] values() {
        return (hva[]) c.clone();
    }
}
