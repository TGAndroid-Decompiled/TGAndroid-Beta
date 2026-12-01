package defpackage;
public final class roa {
    public static final roa a;
    public static final roa b;
    public static final roa[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new roa[]{r0, r1};
    }

    public static roa valueOf(String str) {
        return (roa) Enum.valueOf(roa.class, str);
    }

    public static roa[] values() {
        return (roa[]) c.clone();
    }
}
