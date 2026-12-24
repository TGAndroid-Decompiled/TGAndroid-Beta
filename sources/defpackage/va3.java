package defpackage;
public final class va3 extends oz2 {
    public eb3 a;
    public int b;
    public Object c;
    public final eb3 d;
    public int e;

    public va3(eb3 eb3Var, oz2 oz2Var) {
        super(oz2Var);
        this.d = eb3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.f(this);
    }
}
