package defpackage;
public final class hu4 extends w03 {
    public Object a;
    public int b;
    public final iu4 c;
    public Object d;
    public eu4 e;

    public hu4(iu4 iu4Var, v03 v03Var) {
        super(v03Var);
        this.c = iu4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.d(null, this);
    }
}
