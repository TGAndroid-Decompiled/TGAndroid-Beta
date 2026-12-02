package defpackage;
public final class gu5 extends xy2 {
    public Object a;
    public Object b;
    public final kqf c;
    public int d;

    public gu5(kqf kqfVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = kqfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.C(null, this);
    }
}
