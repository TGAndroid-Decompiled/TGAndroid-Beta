package defpackage;
public final class tda extends gy2 {
    public Object a;
    public final uda b;
    public int c;

    public tda(uda udaVar, gy2 gy2Var) {
        super(gy2Var);
        this.b = udaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
