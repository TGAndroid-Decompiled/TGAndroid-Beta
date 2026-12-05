package defpackage;
public final class up4 extends xy2 {
    public Object a;
    public int b;
    public final nm4 c;
    public nm4 d;
    public pp4 e;
    public xy9 f;

    public up4(nm4 nm4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = nm4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
