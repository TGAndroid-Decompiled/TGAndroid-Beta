package defpackage;
public final class cp4 extends ix2 {
    public dp4 a;
    public Object b;
    public final dp4 c;
    public int d;

    public cp4(dp4 dp4Var, hx2 hx2Var) {
        super(hx2Var);
        this.c = dp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
