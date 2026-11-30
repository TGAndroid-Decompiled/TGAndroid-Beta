package defpackage;
public final class tn4 extends jx2 {
    public un4 a;
    public Object b;
    public final un4 c;
    public int d;

    public tn4(un4 un4Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = un4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
