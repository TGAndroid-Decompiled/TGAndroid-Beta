package defpackage;
public final class uoa {
    public static final uoa a;
    public static final uoa b;
    public static final uoa[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new uoa[]{r0, r1};
    }

    public static uoa valueOf(String str) {
        return (uoa) Enum.valueOf(uoa.class, str);
    }

    public static uoa[] values() {
        return (uoa[]) c.clone();
    }
}
