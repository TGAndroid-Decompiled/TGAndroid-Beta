package defpackage;
public final class ta3 extends ez2 {
    public hg9 a;
    public Object b;
    public final va3 c;
    public int d;

    public ta3(va3 va3Var, ez2 ez2Var) {
        super(ez2Var);
        this.c = va3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
