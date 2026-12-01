package defpackage;
public final class h64 extends j64 {
    public final jb1 c;
    public final l64 d;

    public h64(l64 l64Var, long j, jb1 jb1Var) {
        super(j);
        this.d = l64Var;
        this.c = jb1Var;
    }

    @Override
    public final void run() {
        this.c.C(this.d);
    }

    @Override
    public final String toString() {
        return super.toString() + this.c;
    }
}
