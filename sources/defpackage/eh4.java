package defpackage;
public final class eh4 extends rz2 {
    public fh4 a;
    public Object b;
    public Object c;
    public qh4 d;
    public Object e;
    public final fh4 f;
    public int h;

    public eh4(fh4 fh4Var, rz2 rz2Var) {
        super(rz2Var);
        this.f = fh4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
