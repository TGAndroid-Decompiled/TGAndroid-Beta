package defpackage;
public final class lq4 extends hz2 {
    public hq4 a;
    public Object b;
    public int c;
    public final hq4 d;
    public Object e;

    public lq4(hq4 hq4Var, gz2 gz2Var) {
        super(gz2Var);
        this.d = hq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
