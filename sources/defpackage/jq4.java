package defpackage;
public final class jq4 extends ez2 {
    public fq4 a;
    public Object b;
    public int c;
    public final fq4 d;
    public Object e;

    public jq4(fq4 fq4Var, dz2 dz2Var) {
        super(dz2Var);
        this.d = fq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
