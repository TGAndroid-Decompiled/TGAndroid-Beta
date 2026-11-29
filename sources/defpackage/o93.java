package defpackage;
public final class o93 extends gy2 {
    public w93 a;
    public c3b b;
    public boolean c;
    public Object d;
    public final w93 e;
    public int f;

    public o93(w93 w93Var, fy2 fy2Var) {
        super(fy2Var);
        this.e = w93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
