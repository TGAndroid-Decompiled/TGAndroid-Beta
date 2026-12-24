package defpackage;
public final class ga3 extends oz2 {
    public Object a;
    public Object b;
    public Object c;
    public mj9 d;
    public eb3 e;
    public Object f;
    public final ha3 h;
    public int n;

    public ga3(ha3 ha3Var, oz2 oz2Var) {
        super(oz2Var);
        this.h = ha3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
