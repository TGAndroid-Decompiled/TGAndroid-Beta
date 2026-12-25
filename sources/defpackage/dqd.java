package defpackage;
public abstract class dqd extends yv2 {
    public final nj0 k;

    public dqd(nj0 nj0Var) {
        this.k = nj0Var;
    }

    public void A(lbc lbcVar) {
        n(new mv6(lbcVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override
    public boolean a(d67 d67Var) {
        return this.k.a(d67Var);
    }

    @Override
    public lbc h() {
        return this.k.h();
    }

    @Override
    public final d67 i() {
        return this.k.i();
    }

    @Override
    public boolean j() {
        return this.k.j();
    }

    @Override
    public final void m(kmc kmcVar) {
        this.j = swc.r(null);
        B();
    }

    @Override
    public void t(d67 d67Var) {
        this.k.t(d67Var);
    }

    @Override
    public final qc7 u(Integer num, qc7 qc7Var) {
        Void r1 = (Void) num;
        return z(qc7Var);
    }

    @Override
    public final long v(long j, Integer num) {
        Void r3 = (Void) num;
        return j;
    }

    @Override
    public final int w(int i, Integer num) {
        Void r2 = (Void) num;
        return i;
    }

    @Override
    public final void x(Integer num, nj0 nj0Var, lbc lbcVar) {
        Void r1 = (Void) num;
        A(lbcVar);
    }

    public qc7 z(qc7 qc7Var) {
        return qc7Var;
    }
}
