package defpackage;
public enum a74 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final a74[] e;
    public final byte a;

    static {
        a74 a74Var;
        a74 a74Var2 = L;
        e = new a74[]{M, a74Var2, H, a74Var};
    }

    a74(int i) {
        this.a = i;
    }
}
