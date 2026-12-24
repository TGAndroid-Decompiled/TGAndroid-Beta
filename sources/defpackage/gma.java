package defpackage;
public final class gma extends oz2 {
    public Object a;
    public final hma b;
    public int c;

    public gma(hma hmaVar, oz2 oz2Var) {
        super(oz2Var);
        this.b = hmaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
