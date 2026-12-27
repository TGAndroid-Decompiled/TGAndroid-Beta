package defpackage;
public final class ad3 extends q13 {
    public ld3 a;
    public sx7 b;
    public Object c;
    public final ld3 d;
    public int e;

    public ad3(ld3 ld3Var, q13 q13Var) {
        super(q13Var);
        this.d = ld3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(this);
    }
}
