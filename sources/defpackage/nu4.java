package defpackage;
public final class nu4 extends w03 {
    public ou4 a;
    public Object b;
    public final ou4 c;
    public int d;

    public nu4(ou4 ou4Var, v03 v03Var) {
        super(v03Var);
        this.c = ou4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
