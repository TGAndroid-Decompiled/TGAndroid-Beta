package defpackage;
public final class jnb {
    public static final jnb a;
    public static final jnb b;
    public static final jnb c;
    public static final jnb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new jnb[]{r0, r1, r3};
    }

    public static jnb valueOf(String str) {
        return (jnb) Enum.valueOf(jnb.class, str);
    }

    public static jnb[] values() {
        return (jnb[]) d.clone();
    }
}
