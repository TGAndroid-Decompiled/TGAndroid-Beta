package defpackage;
public enum d54 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final d54[] e;
    public final byte a;

    static {
        d54 d54Var;
        d54 d54Var2 = L;
        e = new d54[]{M, d54Var2, H, d54Var};
    }

    d54(int i) {
        this.a = i;
    }
}
