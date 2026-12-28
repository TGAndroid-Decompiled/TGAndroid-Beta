package defpackage;
public final class sr4 extends vy2 {
    public or4 a;
    public Object b;
    public int c;
    public final or4 d;
    public Object e;

    public sr4(or4 or4Var, uy2 uy2Var) {
        super(uy2Var);
        this.d = or4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
