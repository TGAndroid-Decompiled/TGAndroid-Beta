package defpackage;
public enum t64 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final t64[] e;
    public final byte a;

    static {
        t64 t64Var;
        t64 t64Var2 = L;
        e = new t64[]{M, t64Var2, H, t64Var};
    }

    t64(int i) {
        this.a = i;
    }
}
