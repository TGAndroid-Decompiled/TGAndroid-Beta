package defpackage;
public final class fe4 extends lx2 {
    public ge4 a;
    public Object b;
    public Object c;
    public re4 d;
    public Object e;
    public final ge4 f;
    public int h;

    public fe4(ge4 ge4Var, lx2 lx2Var) {
        super(lx2Var);
        this.f = ge4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
