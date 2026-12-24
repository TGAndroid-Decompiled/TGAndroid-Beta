package defpackage;
public final class r2b extends y13 {
    public String a;
    public p2b b;
    public Object c;
    public final s2b d;
    public int e;

    public r2b(s2b s2bVar, x13 x13Var) {
        super(x13Var);
        this.d = s2bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
