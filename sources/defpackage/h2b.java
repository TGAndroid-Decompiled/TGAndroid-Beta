package defpackage;
public final class h2b extends y13 {
    public i2b a;
    public Object b;
    public final i2b c;
    public int d;

    public h2b(i2b i2bVar, y13 y13Var) {
        super(y13Var);
        this.c = i2bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
