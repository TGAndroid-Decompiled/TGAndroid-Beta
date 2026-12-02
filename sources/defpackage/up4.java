package defpackage;
public final class up4 extends xy2 {
    public pp4 a;
    public Object b;
    public int c;
    public final pp4 d;
    public Object e;

    public up4(pp4 pp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = pp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
