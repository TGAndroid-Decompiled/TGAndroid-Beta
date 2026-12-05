package defpackage;
public final class fg4 extends xy2 {
    public hg4 a;
    public of4 b;
    public boolean c;
    public Object d;
    public final hg4 e;
    public int f;

    public fg4(hg4 hg4Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = hg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
