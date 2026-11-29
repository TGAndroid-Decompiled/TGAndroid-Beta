package defpackage;
public final class qca extends gy2 {
    public Object a;
    public final rca b;
    public int c;

    public qca(rca rcaVar, gy2 gy2Var) {
        super(gy2Var);
        this.b = rcaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
