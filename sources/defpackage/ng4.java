package defpackage;
public final class ng4 extends hz2 {
    public pg4 a;
    public wf4 b;
    public boolean c;
    public Object d;
    public final pg4 e;
    public int f;

    public ng4(pg4 pg4Var, hz2 hz2Var) {
        super(hz2Var);
        this.e = pg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
