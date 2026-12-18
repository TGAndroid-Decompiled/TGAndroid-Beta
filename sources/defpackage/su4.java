package defpackage;
public final class su4 extends w03 {
    public ou4 a;
    public Object b;
    public int c;
    public final ou4 d;
    public Object e;

    public su4(ou4 ou4Var, v03 v03Var) {
        super(v03Var);
        this.d = ou4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
