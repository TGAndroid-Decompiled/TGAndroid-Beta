package defpackage;
public final class af4 extends ey2 {
    public bf4 a;
    public Object b;
    public Object c;
    public mf4 d;
    public Object e;
    public final bf4 f;
    public int h;

    public af4(bf4 bf4Var, ey2 ey2Var) {
        super(ey2Var);
        this.f = bf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
