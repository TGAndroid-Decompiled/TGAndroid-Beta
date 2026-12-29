package defpackage;
public final class q93 extends xy2 {
    public zzf a;
    public Object b;
    public final zzf c;
    public int d;

    public q93(zzf zzfVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = zzfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.f(this);
    }
}
