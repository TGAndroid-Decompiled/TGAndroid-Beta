package defpackage;
public final class f19 {
    public static final f19 a;
    public static final f19[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new f19[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static f19 valueOf(String str) {
        return (f19) Enum.valueOf(f19.class, str);
    }

    public static f19[] values() {
        return (f19[]) b.clone();
    }
}
