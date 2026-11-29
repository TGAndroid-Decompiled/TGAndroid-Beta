package defpackage;
public final class rc9 extends gy2 {
    public cm7 a;
    public Object b;
    public final sc9 c;
    public int d;

    public rc9(sc9 sc9Var, gy2 gy2Var) {
        super(gy2Var);
        this.c = sc9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
