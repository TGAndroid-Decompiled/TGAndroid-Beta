package defpackage;
public final class ex5 extends vy2 {
    public Object a;
    public Object b;
    public final dm5 c;
    public int d;

    public ex5(dm5 dm5Var, vy2 vy2Var) {
        super(vy2Var);
        this.c = dm5Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.d(null, this);
    }
}
