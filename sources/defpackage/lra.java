package defpackage;
public final class lra extends vy2 {
    public String a;
    public jra b;
    public Object c;
    public final mra d;
    public int e;

    public lra(mra mraVar, uy2 uy2Var) {
        super(uy2Var);
        this.d = mraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
