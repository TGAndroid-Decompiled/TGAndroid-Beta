package defpackage;
public final class sq4 extends oz2 {
    public tq4 a;
    public Object b;
    public final tq4 c;
    public int d;

    public sq4(tq4 tq4Var, nz2 nz2Var) {
        super(nz2Var);
        this.c = tq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
