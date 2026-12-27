package defpackage;
public final class vb4 extends xb4 {
    public final td1 c;
    public final zb4 d;

    public vb4(zb4 zb4Var, long j, td1 td1Var) {
        super(j);
        this.d = zb4Var;
        this.c = td1Var;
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
