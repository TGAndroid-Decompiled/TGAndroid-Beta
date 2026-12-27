package defpackage;
public final class mua extends q13 {
    public Object a;
    public final nua b;
    public int c;

    public mua(nua nuaVar, q13 q13Var) {
        super(q13Var);
        this.b = nuaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
