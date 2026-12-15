package defpackage;
public final class kp7 extends rz2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final mp7 e;
    public int f;

    public kp7(mp7 mp7Var, qz2 qz2Var) {
        super(qz2Var);
        this.e = mp7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
