package defpackage;
public final class uq4 extends rz2 {
    public vq4 a;
    public Object b;
    public final vq4 c;
    public int d;

    public uq4(vq4 vq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = vq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
