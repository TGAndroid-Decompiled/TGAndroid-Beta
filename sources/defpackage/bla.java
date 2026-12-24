package defpackage;
public final class bla extends oz2 {
    public Object a;
    public final cla b;
    public int c;

    public bla(cla claVar, oz2 oz2Var) {
        super(oz2Var);
        this.b = claVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
