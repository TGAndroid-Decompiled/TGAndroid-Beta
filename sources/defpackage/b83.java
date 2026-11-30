package defpackage;
public final class b83 extends lx2 {
    public nca a;
    public Object b;
    public final nca c;
    public int d;

    public b83(nca ncaVar, lx2 lx2Var) {
        super(lx2Var);
        this.c = ncaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.m(this);
    }
}
