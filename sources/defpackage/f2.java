package defpackage;
public final class f2 extends w13 {
    public g9a a;
    public Object b;
    public final r29 c;
    public int d;

    public f2(r29 r29Var, v13 v13Var) {
        super(v13Var);
        this.c = r29Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
