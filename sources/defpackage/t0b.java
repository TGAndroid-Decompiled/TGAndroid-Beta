package defpackage;
public final class t0b extends w03 {
    public u0b a;
    public Object b;
    public final u0b c;
    public int d;

    public t0b(u0b u0bVar, w03 w03Var) {
        super(w03Var);
        this.c = u0bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
