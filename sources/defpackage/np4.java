package defpackage;
public final class np4 extends yy2 {
    public Object a;
    public int b;
    public final o17 c;
    public o17 d;
    public hp4 e;

    public np4(o17 o17Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = o17Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
