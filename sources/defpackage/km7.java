package defpackage;
public final class km7 extends ey2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final mm7 e;
    public int f;

    public km7(mm7 mm7Var, dy2 dy2Var) {
        super(dy2Var);
        this.e = mm7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
