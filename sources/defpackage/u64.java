package defpackage;
public enum u64 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final u64[] e;
    public final byte a;

    static {
        u64 u64Var;
        u64 u64Var2 = L;
        e = new u64[]{M, u64Var2, H, u64Var};
    }

    u64(int i) {
        this.a = i;
    }
}
