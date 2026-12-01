package defpackage;
public final class rea extends ey2 {
    public Object a;
    public final sea b;
    public int c;

    public rea(sea seaVar, ey2 ey2Var) {
        super(ey2Var);
        this.b = seaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
