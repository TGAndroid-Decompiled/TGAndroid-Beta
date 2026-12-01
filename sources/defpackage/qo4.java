package defpackage;
public final class qo4 extends ey2 {
    public Object a;
    public int b;
    public final ro4 c;
    public Object d;
    public no4 e;

    public qo4(ro4 ro4Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = ro4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
