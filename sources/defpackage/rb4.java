package defpackage;
public enum rb4 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final rb4[] e;
    public final byte a;

    static {
        rb4 rb4Var;
        rb4 rb4Var2 = L;
        e = new rb4[]{M, rb4Var2, H, rb4Var};
    }

    rb4(int i) {
        this.a = i;
    }
}
