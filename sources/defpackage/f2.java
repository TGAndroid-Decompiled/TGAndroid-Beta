package defpackage;
public final class f2 extends y13 {
    public gaa a;
    public Object b;
    public final r39 c;
    public int d;

    public f2(r39 r39Var, x13 x13Var) {
        super(x13Var);
        this.c = r39Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
