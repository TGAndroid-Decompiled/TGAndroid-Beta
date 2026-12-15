package defpackage;
public final class u0a extends rz2 {
    public zha a;
    public jq7 b;
    public Object c;
    public final zha d;
    public int e;

    public u0a(zha zhaVar, rz2 rz2Var) {
        super(rz2Var);
        this.d = zhaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a0(this);
    }
}
