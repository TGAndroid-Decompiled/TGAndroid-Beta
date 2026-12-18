package defpackage;
public final class rb3 extends w03 {
    public Object a;
    public Object b;
    public Object c;
    public mo9 d;
    public pc3 e;
    public Object f;
    public final sb3 h;
    public int n;

    public rb3(sb3 sb3Var, w03 w03Var) {
        super(w03Var);
        this.h = sb3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
