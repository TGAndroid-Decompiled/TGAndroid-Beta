package defpackage;
public final class ci9 extends hz2 {
    public xp7 a;
    public Object b;
    public final di9 c;
    public int d;

    public ci9(di9 di9Var, hz2 hz2Var) {
        super(hz2Var);
        this.c = di9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
