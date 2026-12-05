package defpackage;
public final class kta extends xy2 {
    public ko7 a;
    public boolean b;
    public Object c;
    public final mta d;
    public int e;

    public kta(mta mtaVar, wy2 wy2Var) {
        super(wy2Var);
        this.d = mtaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
