package defpackage;
public final class pu4 extends w03 {
    public qu4 a;
    public Object b;
    public Object c;
    public final qu4 d;
    public int e;

    public pu4(qu4 qu4Var, v03 v03Var) {
        super(v03Var);
        this.d = qu4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
