package defpackage;
public final class sr4 extends xy2 {
    public Object a;
    public int b;
    public final kf4 c;
    public pr4 d;

    public sr4(kf4 kf4Var, wy2 wy2Var) {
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
