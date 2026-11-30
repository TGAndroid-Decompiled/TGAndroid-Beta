package defpackage;
public final class bqa extends lx2 {
    public jm7 a;
    public boolean b;
    public Object c;
    public final dqa d;
    public int e;

    public bqa(dqa dqaVar, kx2 kx2Var) {
        super(kx2Var);
        this.d = dqaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
