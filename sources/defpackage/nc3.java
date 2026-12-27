package defpackage;
public final class nc3 extends q13 {
    public Object a;
    public Object b;
    public Object c;
    public zp9 d;
    public ld3 e;
    public Object f;
    public final oc3 h;
    public int n;

    public nc3(oc3 oc3Var, q13 q13Var) {
        super(q13Var);
        this.h = oc3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
