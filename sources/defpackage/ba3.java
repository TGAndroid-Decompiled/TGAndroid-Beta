package defpackage;
public final class ba3 extends xy2 {
    public Object a;
    public na3 b;
    public lr2 c;
    public Object d;
    public final na3 e;
    public int f;

    public ba3(na3 na3Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = na3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
