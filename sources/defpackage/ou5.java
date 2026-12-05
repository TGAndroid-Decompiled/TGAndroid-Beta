package defpackage;
public final class ou5 extends xy2 {
    public Object a;
    public Object b;
    public final yrf c;
    public int d;

    public ou5(yrf yrfVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = yrfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.z(null, this);
    }
}
