package defpackage;
public final class bla extends xy2 {
    public Object a;
    public final cla b;
    public int c;

    public bla(cla claVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = claVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
