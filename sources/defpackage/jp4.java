package defpackage;
public final class jp4 extends xy2 {
    public Object a;
    public int b;
    public final kp4 c;
    public Object d;
    public gp4 e;

    public jp4(kp4 kp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = kp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
