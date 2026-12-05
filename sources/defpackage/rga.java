package defpackage;
public final class rga extends xy2 {
    public Object a;
    public final sga b;
    public int c;

    public rga(sga sgaVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = sgaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
