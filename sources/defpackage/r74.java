package defpackage;
public enum r74 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final r74[] e;
    public final byte a;

    static {
        r74 r74Var;
        r74 r74Var2 = L;
        e = new r74[]{M, r74Var2, H, r74Var};
    }

    r74(int i) {
        this.a = i;
    }
}
