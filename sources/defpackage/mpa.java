package defpackage;
public final class mpa extends yy2 {
    public String a;
    public kpa b;
    public Object c;
    public final npa d;
    public int e;

    public mpa(npa npaVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = npaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
