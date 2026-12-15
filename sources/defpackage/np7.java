package defpackage;
public final class np7 extends rz2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final pp7 e;
    public int f;

    public np7(pp7 pp7Var, qz2 qz2Var) {
        super(qz2Var);
        this.e = pp7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
