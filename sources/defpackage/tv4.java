package defpackage;
public final class tv4 extends w13 {
    public Object a;
    public int b;
    public final at4 c;
    public qv4 d;

    public tv4(at4 at4Var, v13 v13Var) {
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
