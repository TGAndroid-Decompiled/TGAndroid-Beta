package defpackage;
public final class ac4 extends cc4 {
    public final xd1 c;
    public final ec4 d;

    public ac4(ec4 ec4Var, long j, xd1 xd1Var) {
        super(j);
        this.d = ec4Var;
        this.c = xd1Var;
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
