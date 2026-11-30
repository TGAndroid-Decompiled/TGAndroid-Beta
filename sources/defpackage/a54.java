package defpackage;
public enum a54 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final a54[] e;
    public final byte a;

    static {
        a54 a54Var;
        a54 a54Var2 = L;
        e = new a54[]{M, a54Var2, H, a54Var};
    }

    a54(int i) {
        this.a = i;
    }
}
