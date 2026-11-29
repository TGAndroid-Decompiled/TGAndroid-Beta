package defpackage;
public final class k93 extends gy2 {
    public Object a;
    public w93 b;
    public br2 c;
    public Object d;
    public final w93 e;
    public int f;

    public k93(w93 w93Var, gy2 gy2Var) {
        super(gy2Var);
        this.e = w93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
