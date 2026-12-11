package defpackage;
public final class oua extends ez2 {
    public kp7 a;
    public boolean b;
    public Object c;
    public final qua d;
    public int e;

    public oua(qua quaVar, dz2 dz2Var) {
        super(dz2Var);
        this.d = quaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
