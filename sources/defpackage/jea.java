package defpackage;
public final class jea extends jx2 {
    public Object a;
    public final kea b;
    public int c;

    public jea(kea keaVar, jx2 jx2Var) {
        super(jx2Var);
        this.b = keaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
