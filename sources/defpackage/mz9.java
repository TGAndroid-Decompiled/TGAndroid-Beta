package defpackage;
public final class mz9 extends ez2 {
    public mga a;
    public kp7 b;
    public Object c;
    public final mga d;
    public int e;

    public mz9(mga mgaVar, ez2 ez2Var) {
        super(ez2Var);
        this.d = mgaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.Z(this);
    }
}
