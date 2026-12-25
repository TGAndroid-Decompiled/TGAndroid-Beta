package defpackage;
public final class sc3 extends w13 {
    public qqa a;
    public Object b;
    public final qqa c;
    public int d;

    public sc3(qqa qqaVar, w13 w13Var) {
        super(w13Var);
        this.c = qqaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.o(this);
    }
}
