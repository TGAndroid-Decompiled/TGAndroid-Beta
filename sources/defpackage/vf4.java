package defpackage;
public final class vf4 extends xy2 {
    public xf4 a;
    public ef4 b;
    public boolean c;
    public Object d;
    public final xf4 e;
    public int f;

    public vf4(xf4 xf4Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = xf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
