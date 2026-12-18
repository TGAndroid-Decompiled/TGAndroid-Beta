package defpackage;
public final class gc3 extends w03 {
    public pc3 a;
    public int b;
    public Object c;
    public final pc3 d;
    public int e;

    public gc3(pc3 pc3Var, w03 w03Var) {
        super(w03Var);
        this.d = pc3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.f(this);
    }
}
