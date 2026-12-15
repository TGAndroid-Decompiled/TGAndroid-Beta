package defpackage;
public final class fla extends rz2 {
    public Object a;
    public final gla b;
    public int c;

    public fla(gla glaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = glaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
