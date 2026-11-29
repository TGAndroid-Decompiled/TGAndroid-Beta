package defpackage;
public final class pea extends gy2 {
    public Object a;
    public final qea b;
    public int c;

    public pea(qea qeaVar, gy2 gy2Var) {
        super(gy2Var);
        this.b = qeaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
