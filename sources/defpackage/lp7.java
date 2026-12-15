package defpackage;
public final class lp7 extends rz2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final np7 e;
    public int f;

    public lp7(np7 np7Var, qz2 qz2Var) {
        super(qz2Var);
        this.e = np7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
