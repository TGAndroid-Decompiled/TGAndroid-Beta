package defpackage;
public final class kg4 extends cz2 {
    public lg4 a;
    public Object b;
    public Object c;
    public wg4 d;
    public Object e;
    public final lg4 f;
    public int h;

    public kg4(lg4 lg4Var, cz2 cz2Var) {
        super(cz2Var);
        this.f = lg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
