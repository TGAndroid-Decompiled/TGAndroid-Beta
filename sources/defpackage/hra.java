package defpackage;
public final class hra extends ey2 {
    public jn7 a;
    public boolean b;
    public Object c;
    public final jra d;
    public int e;

    public hra(jra jraVar, dy2 dy2Var) {
        super(dy2Var);
        this.d = jraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
