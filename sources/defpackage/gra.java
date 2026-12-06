package defpackage;
public final class gra extends cz2 {
    public String a;
    public era b;
    public Object c;
    public final hra d;
    public int e;

    public gra(hra hraVar, bz2 bz2Var) {
        super(bz2Var);
        this.d = hraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
