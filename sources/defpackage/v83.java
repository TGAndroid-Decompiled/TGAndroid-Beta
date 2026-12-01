package defpackage;
public final class v83 extends ey2 {
    public rda a;
    public Object b;
    public final rda c;
    public int d;

    public v83(rda rdaVar, ey2 ey2Var) {
        super(ey2Var);
        this.c = rdaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(this);
    }
}
