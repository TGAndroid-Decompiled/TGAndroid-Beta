package defpackage;
public final class rp4 extends yy2 {
    public sp4 a;
    public Object b;
    public Object c;
    public final sp4 d;
    public int e;

    public rp4(sp4 sp4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = sp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
