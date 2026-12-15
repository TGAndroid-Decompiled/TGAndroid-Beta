package defpackage;
public final class bb3 extends rz2 {
    public jb3 a;
    public hab b;
    public boolean c;
    public Object d;
    public final jb3 e;
    public int f;

    public bb3(jb3 jb3Var, qz2 qz2Var) {
        super(qz2Var);
        this.e = jb3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
