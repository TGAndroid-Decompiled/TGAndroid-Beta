package defpackage;
public final class vq4 extends rz2 {
    public wq4 a;
    public Object b;
    public Object c;
    public final wq4 d;
    public int e;

    public vq4(wq4 wq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.d = wq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
