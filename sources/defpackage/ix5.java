package defpackage;
public final class ix5 extends oz2 {
    public Object a;
    public Object b;
    public final eyf c;
    public int d;

    public ix5(eyf eyfVar, oz2 oz2Var) {
        super(oz2Var);
        this.c = eyfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.B(null, this);
    }
}
