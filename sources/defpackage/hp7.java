package defpackage;
public final class hp7 extends rz2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final jp7 e;
    public int f;

    public hp7(jp7 jp7Var, qz2 qz2Var) {
        super(qz2Var);
        this.e = jp7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
