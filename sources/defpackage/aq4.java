package defpackage;
public final class aq4 extends ez2 {
    public Object a;
    public int b;
    public final bq4 c;
    public bq4 d;
    public vp4 e;
    public uz9 f;

    public aq4(bq4 bq4Var, dz2 dz2Var) {
        super(dz2Var);
        this.c = bq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.i(null, this);
    }
}
