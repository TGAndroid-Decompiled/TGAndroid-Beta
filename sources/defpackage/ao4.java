package defpackage;
public final class ao4 extends gy2 {
    public bo4 a;
    public Object b;
    public Object c;
    public final bo4 d;
    public int e;

    public ao4(bo4 bo4Var, fy2 fy2Var) {
        super(fy2Var);
        this.d = bo4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
