package defpackage;
public final class ha3 extends cz2 {
    public sa3 a;
    public qo7 b;
    public Object c;
    public final sa3 d;
    public int e;

    public ha3(sa3 sa3Var, cz2 cz2Var) {
        super(cz2Var);
        this.d = sa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(this);
    }
}
