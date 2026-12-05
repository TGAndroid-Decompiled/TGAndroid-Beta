package defpackage;
public abstract class pbd extends ys2 {
    public final qh0 k;

    public pbd(qh0 qh0Var) {
        this.k = qh0Var;
    }

    public void A(nzb nzbVar) {
        n(new om6(nzbVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override
    public boolean a(nx6 nx6Var) {
        return this.k.a(nx6Var);
    }

    @Override
    public nzb h() {
        return this.k.h();
    }

    @Override
    public final nx6 i() {
        return this.k.i();
    }

    @Override
    public boolean j() {
        return this.k.j();
    }

    @Override
    public final void m(hac hacVar) {
        this.j = wjc.q(null);
        B();
    }

    @Override
    public void t(nx6 nx6Var) {
        this.k.t(nx6Var);
    }

    @Override
    public final d47 u(Integer num, d47 d47Var) {
        Void r1 = (Void) num;
        return z(d47Var);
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
    public final void x(Integer num, qh0 qh0Var, nzb nzbVar) {
        Void r1 = (Void) num;
        A(nzbVar);
    }

    public d47 z(d47 d47Var) {
        return d47Var;
    }
}
