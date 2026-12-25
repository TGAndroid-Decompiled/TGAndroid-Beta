package defpackage;
public final class u4b extends w13 {
    public Object a;
    public ix7 b;
    public Object c;
    public final x4b d;
    public int e;

    public u4b(x4b x4bVar, v13 v13Var) {
        super(v13Var);
        this.d = x4bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
