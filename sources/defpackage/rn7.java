package defpackage;
public final class rn7 extends cz2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final tn7 e;
    public int f;

    public rn7(tn7 tn7Var, bz2 bz2Var) {
        super(bz2Var);
        this.e = tn7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
