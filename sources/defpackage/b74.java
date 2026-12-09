package defpackage;
public enum b74 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final b74[] e;
    public final byte a;

    static {
        b74 b74Var;
        b74 b74Var2 = L;
        e = new b74[]{M, b74Var2, H, b74Var};
    }

    b74(int i) {
        this.a = i;
    }
}
