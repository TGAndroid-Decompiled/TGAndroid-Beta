package defpackage;
public final class o93 extends xy2 {
    public gea a;
    public Object b;
    public final gea c;
    public int d;

    public o93(gea geaVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = geaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(this);
    }
}
