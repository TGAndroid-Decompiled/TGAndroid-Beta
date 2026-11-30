package defpackage;
public final class sn4 extends lx2 {
    public Object a;
    public int b;
    public final tn4 c;
    public Object d;
    public pn4 e;

    public sn4(tn4 tn4Var, kx2 kx2Var) {
        super(kx2Var);
        this.c = tn4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
