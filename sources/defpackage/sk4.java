package defpackage;
public final class sk4 extends w03 {
    public uk4 a;
    public ak4 b;
    public boolean c;
    public Object d;
    public final uk4 e;
    public int f;

    public sk4(uk4 uk4Var, w03 w03Var) {
        super(w03Var);
        this.e = uk4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
