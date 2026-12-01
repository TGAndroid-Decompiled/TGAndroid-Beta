package defpackage;
public final class gra extends ey2 {
    public Object a;
    public jn7 b;
    public Object c;
    public final jra d;
    public int e;

    public gra(jra jraVar, dy2 dy2Var) {
        super(dy2Var);
        this.d = jraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
