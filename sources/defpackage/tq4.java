package defpackage;
public final class tq4 extends rz2 {
    public uq4 a;
    public Object b;
    public final uq4 c;
    public int d;

    public tq4(uq4 uq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = uq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
