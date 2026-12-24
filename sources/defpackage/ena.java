package defpackage;
public final class ena extends oz2 {
    public Object a;
    public final fna b;
    public int c;

    public ena(fna fnaVar, oz2 oz2Var) {
        super(oz2Var);
        this.b = fnaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
