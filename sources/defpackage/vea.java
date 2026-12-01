package defpackage;
public final class vea extends ey2 {
    public Object a;
    public final wea b;
    public int c;

    public vea(wea weaVar, ey2 ey2Var) {
        super(ey2Var);
        this.b = weaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
