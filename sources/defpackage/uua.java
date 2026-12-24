package defpackage;
public final class uua extends y13 {
    public Object a;
    public final vua b;
    public int c;

    public uua(vua vuaVar, y13 y13Var) {
        super(y13Var);
        this.b = vuaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
