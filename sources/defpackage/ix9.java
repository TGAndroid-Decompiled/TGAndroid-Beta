package defpackage;
public final class ix9 extends yy2 {
    public hea a;
    public zn7 b;
    public Object c;
    public final hea d;
    public int e;

    public ix9(hea heaVar, yy2 yy2Var) {
        super(yy2Var);
        this.d = heaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.D(this);
    }
}
