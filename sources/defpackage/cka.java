package defpackage;
public final class cka extends vy2 {
    public Object a;
    public final dka b;
    public int c;

    public cka(dka dkaVar, vy2 vy2Var) {
        super(vy2Var);
        this.b = dkaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
