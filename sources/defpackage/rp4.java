package defpackage;
public final class rp4 extends xy2 {
    public Object a;
    public int b;
    public final sp4 c;
    public op4 d;

    public rp4(sp4 sp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = sp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
