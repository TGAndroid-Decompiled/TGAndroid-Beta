package defpackage;
public final class aq4 extends cz2 {
    public bq4 a;
    public Object b;
    public final bq4 c;
    public int d;

    public aq4(bq4 bq4Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = bq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
