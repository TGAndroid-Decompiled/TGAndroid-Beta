package defpackage;
public final class rpa {
    public static final rpa a;
    public static final rpa b;
    public static final rpa[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new rpa[]{r0, r1};
    }

    public static rpa valueOf(String str) {
        return (rpa) Enum.valueOf(rpa.class, str);
    }

    public static rpa[] values() {
        return (rpa[]) c.clone();
    }
}
