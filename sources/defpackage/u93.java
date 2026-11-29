package defpackage;
public final class u93 extends gy2 {
    public fb9 a;
    public Object b;
    public final w93 c;
    public int d;

    public u93(w93 w93Var, gy2 gy2Var) {
        super(gy2Var);
        this.c = w93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
