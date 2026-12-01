package defpackage;
public final class qga extends ey2 {
    public Object a;
    public final rga b;
    public int c;

    public qga(rga rgaVar, ey2 ey2Var) {
        super(ey2Var);
        this.b = rgaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
