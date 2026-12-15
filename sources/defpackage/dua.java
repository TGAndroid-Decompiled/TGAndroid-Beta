package defpackage;
public final class dua {
    public static final dua a;
    public static final dua b;
    public static final dua[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new dua[]{r0, r1};
    }

    public static dua valueOf(String str) {
        return (dua) Enum.valueOf(dua.class, str);
    }

    public static dua[] values() {
        return (dua[]) c.clone();
    }
}
