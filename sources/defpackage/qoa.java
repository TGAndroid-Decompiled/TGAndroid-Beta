package defpackage;
public final class qoa {
    public static final qoa a;
    public static final qoa b;
    public static final qoa[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new qoa[]{r0, r1};
    }

    public static qoa valueOf(String str) {
        return (qoa) Enum.valueOf(qoa.class, str);
    }

    public static qoa[] values() {
        return (qoa[]) c.clone();
    }
}
