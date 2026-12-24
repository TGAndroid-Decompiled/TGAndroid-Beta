package defpackage;
public final class tv4 extends y13 {
    public uv4 a;
    public Object b;
    public Object c;
    public final uv4 d;
    public int e;

    public tv4(uv4 uv4Var, x13 x13Var) {
        super(x13Var);
        this.d = uv4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
