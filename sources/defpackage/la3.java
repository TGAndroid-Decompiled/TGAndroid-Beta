package defpackage;
public final class la3 extends rz2 {
    public Object a;
    public Object b;
    public Object c;
    public ph9 d;
    public jb3 e;
    public Object f;
    public final ma3 h;
    public int n;

    public la3(ma3 ma3Var, rz2 rz2Var) {
        super(rz2Var);
        this.h = ma3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
