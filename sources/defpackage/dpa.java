package defpackage;
public final class dpa {
    public static final dpa a;
    public static final dpa b;
    public static final dpa[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new dpa[]{r0, r1};
    }

    public static dpa valueOf(String str) {
        return (dpa) Enum.valueOf(dpa.class, str);
    }

    public static dpa[] values() {
        return (dpa[]) c.clone();
    }
}
