package defpackage;
public final class akc {
    public static final akc a;
    public static final akc b;
    public static final akc c;
    public static final akc[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new akc[]{r0, r1, r3};
    }

    public static akc valueOf(String str) {
        return (akc) Enum.valueOf(akc.class, str);
    }

    public static akc[] values() {
        return (akc[]) d.clone();
    }
}
