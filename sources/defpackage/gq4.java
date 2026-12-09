package defpackage;
public final class gq4 extends hz2 {
    public hq4 a;
    public Object b;
    public final hq4 c;
    public int d;

    public gq4(hq4 hq4Var, gz2 gz2Var) {
        super(gz2Var);
        this.c = hq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
