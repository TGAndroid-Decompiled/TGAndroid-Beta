package defpackage;
public final class u8b extends hz2 {
    public v8b a;
    public xp4 b;
    public w8b c;
    public v06 d;
    public Object e;
    public Object f;
    public final v8b h;
    public int n;

    public u8b(v8b v8bVar, gz2 gz2Var) {
        super(gz2Var);
        this.h = v8bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        this.h.i(null, this);
        return c03.a;
    }
}
