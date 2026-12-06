package defpackage;
public final class az9 extends cz2 {
    public zfa a;
    public qo7 b;
    public Object c;
    public final zfa d;
    public int e;

    public az9(zfa zfaVar, cz2 cz2Var) {
        super(cz2Var);
        this.d = zfaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.F(this);
    }
}
