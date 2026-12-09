package defpackage;
public final class asa {
    public static final asa a;
    public static final asa b;
    public static final asa[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new asa[]{r0, r1};
    }

    public static asa valueOf(String str) {
        return (asa) Enum.valueOf(asa.class, str);
    }

    public static asa[] values() {
        return (asa[]) c.clone();
    }
}
