package defpackage;
public final class og9 extends xy2 {
    public ko7 a;
    public Object b;
    public final pg9 c;
    public int d;

    public og9(pg9 pg9Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = pg9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
