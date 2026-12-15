package defpackage;
public final class dh4 extends rz2 {
    public fh4 a;
    public mg4 b;
    public boolean c;
    public Object d;
    public final fh4 e;
    public int f;

    public dh4(fh4 fh4Var, rz2 rz2Var) {
        super(rz2Var);
        this.e = fh4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
