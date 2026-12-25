package defpackage;
public final class r1b extends w13 {
    public String a;
    public p1b b;
    public Object c;
    public final s1b d;
    public int e;

    public r1b(s1b s1bVar, v13 v13Var) {
        super(v13Var);
        this.d = s1bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
