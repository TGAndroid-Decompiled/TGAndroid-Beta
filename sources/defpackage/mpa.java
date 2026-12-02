package defpackage;
public final class mpa extends xy2 {
    public String a;
    public kpa b;
    public Object c;
    public final npa d;
    public int e;

    public mpa(npa npaVar, wy2 wy2Var) {
        super(wy2Var);
        this.d = npaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
