package defpackage;
public final class hra extends ey2 {
    public Object a;
    public jn7 b;
    public Object c;
    public final kra d;
    public int e;

    public hra(kra kraVar, dy2 dy2Var) {
        super(dy2Var);
        this.d = kraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
