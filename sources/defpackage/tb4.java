package defpackage;
public enum tb4 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final tb4[] e;
    public final byte a;

    static {
        tb4 tb4Var;
        tb4 tb4Var2 = L;
        e = new tb4[]{M, tb4Var2, H, tb4Var};
    }

    tb4(int i) {
        this.a = i;
    }
}
