package defpackage;
public final class vp4 extends xy2 {
    public Object a;
    public int b;
    public final y17 c;
    public y17 d;
    public pp4 e;

    public vp4(y17 y17Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = y17Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
