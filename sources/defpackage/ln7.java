package defpackage;
public final class ln7 extends xy2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final nn7 e;
    public int f;

    public ln7(nn7 nn7Var, wy2 wy2Var) {
        super(wy2Var);
        this.e = nn7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
