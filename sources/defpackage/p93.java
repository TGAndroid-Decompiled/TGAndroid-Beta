package defpackage;
public final class p93 extends xy2 {
    public Object a;
    public Object b;
    public Object c;
    public ef9 d;
    public na3 e;
    public Object f;
    public final q93 h;
    public int n;

    public p93(q93 q93Var, xy2 xy2Var) {
        super(xy2Var);
        this.h = q93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
