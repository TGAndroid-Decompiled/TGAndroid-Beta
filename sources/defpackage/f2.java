package defpackage;
public final class f2 extends vy2 {
    public j0a a;
    public Object b;
    public final f98 c;
    public int d;

    public f2(f98 f98Var, uy2 uy2Var) {
        super(uy2Var);
        this.c = f98Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
