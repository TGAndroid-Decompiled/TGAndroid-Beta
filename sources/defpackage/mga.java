package defpackage;
public final class mga extends xy2 {
    public Object a;
    public final nga b;
    public int c;

    public mga(nga ngaVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = ngaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
