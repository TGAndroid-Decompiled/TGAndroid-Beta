package defpackage;
public final class h1b extends w13 {
    public i1b a;
    public Object b;
    public final i1b c;
    public int d;

    public h1b(i1b i1bVar, w13 w13Var) {
        super(w13Var);
        this.c = i1bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
