package defpackage;
public final class iq4 extends ez2 {
    public Object a;
    public int b;
    public final w27 c;
    public fq4 d;

    public iq4(w27 w27Var, dz2 dz2Var) {
        super(dz2Var);
        this.c = w27Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.i(null, this);
    }
}
