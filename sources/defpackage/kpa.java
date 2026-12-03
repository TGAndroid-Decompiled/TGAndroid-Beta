package defpackage;
public final class kpa {
    public static final kpa a;
    public static final kpa b;
    public static final kpa[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new kpa[]{r0, r1};
    }

    public static kpa valueOf(String str) {
        return (kpa) Enum.valueOf(kpa.class, str);
    }

    public static kpa[] values() {
        return (kpa[]) c.clone();
    }
}
