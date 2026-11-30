package defpackage;
public final class aqa extends lx2 {
    public Object a;
    public jm7 b;
    public Object c;
    public final dqa d;
    public int e;

    public aqa(dqa dqaVar, kx2 kx2Var) {
        super(kx2Var);
        this.d = dqaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
