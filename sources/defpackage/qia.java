package defpackage;
public final class qia extends xy2 {
    public Object a;
    public final ria b;
    public int c;

    public qia(ria riaVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = riaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
