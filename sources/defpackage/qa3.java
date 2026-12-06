package defpackage;
public final class qa3 extends cz2 {
    public mf9 a;
    public Object b;
    public final sa3 c;
    public int d;

    public qa3(sa3 sa3Var, cz2 cz2Var) {
        super(cz2Var);
        this.c = sa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
