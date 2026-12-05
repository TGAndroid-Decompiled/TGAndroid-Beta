package defpackage;
public final class sp4 extends xy2 {
    public Object a;
    public int b;
    public final tp4 c;
    public Object d;
    public pp4 e;

    public sp4(tp4 tp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = tp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
