package defpackage;
public final class uf4 extends xy2 {
    public wf4 a;
    public df4 b;
    public boolean c;
    public Object d;
    public final wf4 e;
    public int f;

    public uf4(wf4 wf4Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = wf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
