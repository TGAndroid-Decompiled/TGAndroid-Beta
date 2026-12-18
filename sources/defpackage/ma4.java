package defpackage;
public enum ma4 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final ma4[] e;
    public final byte a;

    static {
        ma4 ma4Var;
        ma4 ma4Var2 = L;
        e = new ma4[]{M, ma4Var2, H, ma4Var};
    }

    ma4(int i) {
        this.a = i;
    }
}
