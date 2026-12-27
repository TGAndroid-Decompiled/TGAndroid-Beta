package defpackage;
public final class dd3 extends q13 {
    public ld3 a;
    public rjb b;
    public boolean c;
    public Object d;
    public final ld3 e;
    public int f;

    public dd3(ld3 ld3Var, p13 p13Var) {
        super(p13Var);
        this.e = ld3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
