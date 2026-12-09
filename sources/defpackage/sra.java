package defpackage;
public final class sra extends hz2 {
    public tra a;
    public Object b;
    public final tra c;
    public int d;

    public sra(tra traVar, hz2 hz2Var) {
        super(hz2Var);
        this.c = traVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
