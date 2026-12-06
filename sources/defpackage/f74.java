package defpackage;
public final class f74 extends h74 {
    public final bc1 c;
    public final j74 d;

    public f74(j74 j74Var, long j, bc1 bc1Var) {
        super(j);
        this.d = j74Var;
        this.c = bc1Var;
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
