package defpackage;
public enum nb4 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final nb4[] e;
    public final byte a;

    static {
        nb4 nb4Var;
        nb4 nb4Var2 = L;
        e = new nb4[]{M, nb4Var2, H, nb4Var};
    }

    nb4(int i) {
        this.a = i;
    }
}
