package defpackage;
public final class vkb {
    public static final vkb a;
    public static final vkb b;
    public static final vkb c;
    public static final vkb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new vkb[]{r0, r1, r3};
    }

    public static vkb valueOf(String str) {
        return (vkb) Enum.valueOf(vkb.class, str);
    }

    public static vkb[] values() {
        return (vkb[]) d.clone();
    }
}
