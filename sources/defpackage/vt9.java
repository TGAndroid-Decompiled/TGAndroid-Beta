package defpackage;
public final class vt9 {
    public static final vt9 a;
    public static final vt9 b;
    public static final vt9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new vt9[]{r0, r1};
    }

    public static vt9 valueOf(String str) {
        return (vt9) Enum.valueOf(vt9.class, str);
    }

    public static vt9[] values() {
        return (vt9[]) c.clone();
    }
}
