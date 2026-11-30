package defpackage;
public final class pv9 extends lx2 {
    public nca a;
    public jm7 b;
    public Object c;
    public final nca d;
    public int e;

    public pv9(nca ncaVar, lx2 lx2Var) {
        super(lx2Var);
        this.d = ncaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.F(this);
    }
}
