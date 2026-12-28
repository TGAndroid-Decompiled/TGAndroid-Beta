package defpackage;
public final class nr4 extends vy2 {
    public or4 a;
    public Object b;
    public final or4 c;
    public int d;

    public nr4(or4 or4Var, uy2 uy2Var) {
        super(uy2Var);
        this.c = or4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
