package defpackage;
public final class bh4 extends oz2 {
    public ch4 a;
    public Object b;
    public Object c;
    public nh4 d;
    public Object e;
    public final ch4 f;
    public int h;

    public bh4(ch4 ch4Var, oz2 oz2Var) {
        super(oz2Var);
        this.f = ch4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
