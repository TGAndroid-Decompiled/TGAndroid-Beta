package defpackage;
public final class bf4 extends ey2 {
    public cf4 a;
    public Object b;
    public Object c;
    public nf4 d;
    public Object e;
    public final cf4 f;
    public int h;

    public bf4(cf4 cf4Var, ey2 ey2Var) {
        super(ey2Var);
        this.f = cf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
