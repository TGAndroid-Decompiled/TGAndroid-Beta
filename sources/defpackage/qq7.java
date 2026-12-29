package defpackage;
public final class qq7 extends xy2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final sq7 e;
    public int f;

    public qq7(sq7 sq7Var, wy2 wy2Var) {
        super(wy2Var);
        this.e = sq7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
