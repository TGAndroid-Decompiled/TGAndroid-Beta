package defpackage;
public final class bpa extends xy2 {
    public cpa a;
    public Object b;
    public final cpa c;
    public int d;

    public bpa(cpa cpaVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = cpaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
