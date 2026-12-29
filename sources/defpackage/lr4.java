package defpackage;
public final class lr4 extends xy2 {
    public Object a;
    public int b;
    public final ey3 c;
    public ey3 d;
    public gr4 e;
    public c2a f;

    public lr4(ey3 ey3Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = ey3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
