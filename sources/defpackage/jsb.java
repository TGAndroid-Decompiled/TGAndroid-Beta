package defpackage;
public final class jsb {
    public static final jsb a;
    public static final jsb b;
    public static final jsb c;
    public static final jsb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new jsb[]{r0, r1, r3};
    }

    public static jsb valueOf(String str) {
        return (jsb) Enum.valueOf(jsb.class, str);
    }

    public static jsb[] values() {
        return (jsb[]) d.clone();
    }
}
