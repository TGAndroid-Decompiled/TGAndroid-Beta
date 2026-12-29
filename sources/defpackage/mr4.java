package defpackage;
public final class mr4 extends xy2 {
    public Object a;
    public int b;
    public final kf4 c;
    public kf4 d;
    public gr4 e;

    public mr4(kf4 kf4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = kf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
