package defpackage;
public final class c74 extends e74 {
    public final wb1 c;
    public final g74 d;

    public c74(g74 g74Var, long j, wb1 wb1Var) {
        super(j);
        this.d = g74Var;
        this.c = wb1Var;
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
