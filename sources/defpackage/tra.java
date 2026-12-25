package defpackage;
public final class tra extends w13 {
    public Object a;
    public final ura b;
    public int c;

    public tra(ura uraVar, w13 w13Var) {
        super(w13Var);
        this.b = uraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
