package defpackage;
public final class eq4 extends ez2 {
    public fq4 a;
    public Object b;
    public final fq4 c;
    public int d;

    public eq4(fq4 fq4Var, dz2 dz2Var) {
        super(dz2Var);
        this.c = fq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
