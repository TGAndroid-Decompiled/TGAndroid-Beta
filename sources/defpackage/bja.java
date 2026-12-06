package defpackage;
public final class bja extends cz2 {
    public Object a;
    public final cja b;
    public int c;

    public bja(cja cjaVar, cz2 cz2Var) {
        super(cz2Var);
        this.b = cjaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
