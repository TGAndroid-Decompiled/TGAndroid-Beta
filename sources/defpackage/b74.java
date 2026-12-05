package defpackage;
public final class b74 extends d74 {
    public final wb1 c;
    public final f74 d;

    public b74(f74 f74Var, long j, wb1 wb1Var) {
        super(j);
        this.d = f74Var;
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
