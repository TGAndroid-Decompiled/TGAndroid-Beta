package defpackage;
public final class tq4 extends rz2 {
    public uq4 a;
    public Object b;
    public Object c;
    public final uq4 d;
    public int e;

    public tq4(uq4 uq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.d = uq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
