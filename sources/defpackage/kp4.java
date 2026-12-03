package defpackage;
public final class kp4 extends xy2 {
    public Object a;
    public int b;
    public final dm4 c;
    public dm4 d;
    public fp4 e;
    public px9 f;

    public kp4(dm4 dm4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = dm4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
