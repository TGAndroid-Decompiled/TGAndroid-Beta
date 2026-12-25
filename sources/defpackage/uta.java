package defpackage;
public final class uta extends w13 {
    public Object a;
    public final vta b;
    public int c;

    public uta(vta vtaVar, w13 w13Var) {
        super(w13Var);
        this.b = vtaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
