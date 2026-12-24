package defpackage;
public final class uq4 extends oz2 {
    public vq4 a;
    public Object b;
    public Object c;
    public final vq4 d;
    public int e;

    public uq4(vq4 vq4Var, nz2 nz2Var) {
        super(nz2Var);
        this.d = vq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
