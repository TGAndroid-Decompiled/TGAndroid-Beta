package defpackage;
public final class gr8 {
    public static final gr8 a;
    public static final gr8 b;
    public static final gr8 c;
    public static final gr8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new gr8[]{r0, r1, r3};
    }

    public static gr8 valueOf(String str) {
        return (gr8) Enum.valueOf(gr8.class, str);
    }

    public static gr8[] values() {
        return (gr8[]) d.clone();
    }
}
