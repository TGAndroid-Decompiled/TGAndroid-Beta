package defpackage;
public final class voa {
    public static final voa a;
    public static final voa b;
    public static final voa[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new voa[]{r0, r1};
    }

    public static voa valueOf(String str) {
        return (voa) Enum.valueOf(voa.class, str);
    }

    public static voa[] values() {
        return (voa[]) c.clone();
    }
}
