package defpackage;
public final class pl4 extends q13 {
    public rl4 a;
    public xk4 b;
    public boolean c;
    public Object d;
    public final rl4 e;
    public int f;

    public pl4(rl4 rl4Var, q13 q13Var) {
        super(q13Var);
        this.e = rl4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
