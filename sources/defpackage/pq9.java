package defpackage;
public final class pq9 extends w13 {
    public ix7 a;
    public Object b;
    public final qq9 c;
    public int d;

    public pq9(qq9 qq9Var, w13 w13Var) {
        super(w13Var);
        this.c = qq9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
