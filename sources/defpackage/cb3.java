package defpackage;
public final class cb3 extends oz2 {
    public kj9 a;
    public Object b;
    public final eb3 c;
    public int d;

    public cb3(eb3 eb3Var, oz2 oz2Var) {
        super(oz2Var);
        this.c = eb3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
