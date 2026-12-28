package defpackage;
public final class ca3 extends vy2 {
    public Object a;
    public oa3 b;
    public rr2 c;
    public Object d;
    public final oa3 e;
    public int f;

    public ca3(oa3 oa3Var, vy2 vy2Var) {
        super(vy2Var);
        this.e = oa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
