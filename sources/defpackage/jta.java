package defpackage;
public final class jta extends xy2 {
    public Object a;
    public ko7 b;
    public Object c;
    public final mta d;
    public int e;

    public jta(mta mtaVar, wy2 wy2Var) {
        super(wy2Var);
        this.d = mtaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
