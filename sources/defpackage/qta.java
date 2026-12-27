package defpackage;
public final class qta extends q13 {
    public Object a;
    public final rta b;
    public int c;

    public qta(rta rtaVar, q13 q13Var) {
        super(q13Var);
        this.b = rtaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
