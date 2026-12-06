package defpackage;
public final class fq4 extends cz2 {
    public bq4 a;
    public Object b;
    public int c;
    public final bq4 d;
    public Object e;

    public fq4(bq4 bq4Var, bz2 bz2Var) {
        super(bz2Var);
        this.d = bq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
