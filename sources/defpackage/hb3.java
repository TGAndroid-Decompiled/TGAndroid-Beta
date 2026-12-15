package defpackage;
public final class hb3 extends rz2 {
    public nh9 a;
    public Object b;
    public final jb3 c;
    public int d;

    public hb3(jb3 jb3Var, rz2 rz2Var) {
        super(rz2Var);
        this.c = jb3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
