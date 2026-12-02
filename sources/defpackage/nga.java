package defpackage;
public final class nga extends xy2 {
    public Object a;
    public final oga b;
    public int c;

    public nga(oga ogaVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = ogaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
