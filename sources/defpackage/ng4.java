package defpackage;
public final class ng4 extends ez2 {
    public og4 a;
    public Object b;
    public Object c;
    public zg4 d;
    public Object e;
    public final og4 f;
    public int h;

    public ng4(og4 og4Var, ez2 ez2Var) {
        super(ez2Var);
        this.f = og4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
