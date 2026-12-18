package defpackage;
public final class nc3 extends w03 {
    public ko9 a;
    public Object b;
    public final pc3 c;
    public int d;

    public nc3(pc3 pc3Var, w03 w03Var) {
        super(w03Var);
        this.c = pc3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
