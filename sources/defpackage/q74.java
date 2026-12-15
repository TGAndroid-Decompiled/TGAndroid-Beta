package defpackage;
public enum q74 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final q74[] e;
    public final byte a;

    static {
        q74 q74Var;
        q74 q74Var2 = L;
        e = new q74[]{M, q74Var2, H, q74Var};
    }

    q74(int i) {
        this.a = i;
    }
}
