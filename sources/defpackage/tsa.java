package defpackage;
public final class tsa extends y13 {
    public Object a;
    public final usa b;
    public int c;

    public tsa(usa usaVar, y13 y13Var) {
        super(y13Var);
        this.b = usaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
