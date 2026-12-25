package defpackage;
public final class nv4 extends w13 {
    public Object a;
    public int b;
    public final at4 c;
    public at4 d;
    public hv4 e;

    public nv4(at4 at4Var, v13 v13Var) {
        super(v13Var);
        this.c = at4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
