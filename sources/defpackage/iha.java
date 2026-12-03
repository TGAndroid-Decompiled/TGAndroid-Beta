package defpackage;
public final class iha extends xy2 {
    public Object a;
    public final jha b;
    public int c;

    public iha(jha jhaVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = jhaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
