package defpackage;
public final class hp4 extends ix2 {
    public dp4 a;
    public Object b;
    public int c;
    public final dp4 d;
    public Object e;

    public hp4(dp4 dp4Var, hx2 hx2Var) {
        super(hx2Var);
        this.d = dp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
