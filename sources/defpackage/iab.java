package defpackage;
public final class iab extends rz2 {
    public jab a;
    public lq4 b;
    public kab c;
    public u16 d;
    public Object e;
    public Object f;
    public final jab h;
    public int n;

    public iab(jab jabVar, qz2 qz2Var) {
        super(qz2Var);
        this.h = jabVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        this.h.g(null, this);
        return m03.a;
    }
}
