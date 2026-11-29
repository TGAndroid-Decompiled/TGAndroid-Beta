package defpackage;
public final class ge4 extends gy2 {
    public he4 a;
    public Object b;
    public Object c;
    public se4 d;
    public Object e;
    public final he4 f;
    public int h;

    public ge4(he4 he4Var, gy2 gy2Var) {
        super(gy2Var);
        this.f = he4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
