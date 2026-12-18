package defpackage;
public final class qb3 extends w03 {
    public zpa a;
    public Object b;
    public final zpa c;
    public int d;

    public qb3(zpa zpaVar, w03 w03Var) {
        super(w03Var);
        this.c = zpaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.n(this);
    }
}
