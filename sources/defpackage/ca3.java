package defpackage;
public final class ca3 extends xy2 {
    public na3 a;
    public yn7 b;
    public Object c;
    public final na3 d;
    public int e;

    public ca3(na3 na3Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = na3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(this);
    }
}
