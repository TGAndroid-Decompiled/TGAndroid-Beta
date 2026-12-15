package defpackage;
public final class sq4 extends rz2 {
    public Object a;
    public int b;
    public final x37 c;
    public x37 d;
    public lq4 e;

    public sq4(x37 x37Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = x37Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
