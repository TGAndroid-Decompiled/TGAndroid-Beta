package defpackage;
public final class an7 extends xy2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final cn7 e;
    public int f;

    public an7(cn7 cn7Var, wy2 wy2Var) {
        super(wy2Var);
        this.e = cn7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
