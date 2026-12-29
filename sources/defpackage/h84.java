package defpackage;
public final class h84 extends j84 {
    public final mc1 c;
    public final l84 d;

    public h84(l84 l84Var, long j, mc1 mc1Var) {
        super(j);
        this.d = l84Var;
        this.c = mc1Var;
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
