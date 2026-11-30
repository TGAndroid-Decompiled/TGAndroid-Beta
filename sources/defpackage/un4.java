package defpackage;
public final class un4 extends lx2 {
    public Object a;
    public int b;
    public final vz6 c;
    public vz6 d;
    public pn4 e;
    public xv9 f;

    public un4(vz6 vz6Var, kx2 kx2Var) {
        super(kx2Var);
        this.c = vz6Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
