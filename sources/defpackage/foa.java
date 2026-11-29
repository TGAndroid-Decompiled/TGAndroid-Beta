package defpackage;
public final class foa {
    public static final foa a;
    public static final foa b;
    public static final foa[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new foa[]{r0, r1};
    }

    public static foa valueOf(String str) {
        return (foa) Enum.valueOf(foa.class, str);
    }

    public static foa[] values() {
        return (foa[]) c.clone();
    }
}
