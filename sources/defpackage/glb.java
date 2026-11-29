package defpackage;
public final class glb {
    public static final glb a;
    public static final glb b;
    public static final glb c;
    public static final glb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new glb[]{r0, r1, r3};
    }

    public static glb valueOf(String str) {
        return (glb) Enum.valueOf(glb.class, str);
    }

    public static glb[] values() {
        return (glb[]) d.clone();
    }
}
