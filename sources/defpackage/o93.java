package defpackage;
public final class o93 extends xy2 {
    public ofa a;
    public Object b;
    public final ofa c;
    public int d;

    public o93(ofa ofaVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = ofaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(this);
    }
}
