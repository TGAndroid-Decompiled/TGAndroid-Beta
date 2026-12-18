package defpackage;
public final class cra extends w03 {
    public Object a;
    public final dra b;
    public int c;

    public cra(dra draVar, w03 w03Var) {
        super(w03Var);
        this.b = draVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
