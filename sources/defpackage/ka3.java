package defpackage;
public final class ka3 extends cz2 {
    public sa3 a;
    public x7b b;
    public boolean c;
    public Object d;
    public final sa3 e;
    public int f;

    public ka3(sa3 sa3Var, bz2 bz2Var) {
        super(bz2Var);
        this.e = sa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
