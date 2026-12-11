package defpackage;
public final class i74 extends k74 {
    public final gc1 c;
    public final m74 d;

    public i74(m74 m74Var, long j, gc1 gc1Var) {
        super(j);
        this.d = m74Var;
        this.c = gc1Var;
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
