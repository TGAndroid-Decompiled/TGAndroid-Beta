package defpackage;
public abstract class vbd extends ct2 {
    public final uh0 k;

    public vbd(uh0 uh0Var) {
        this.k = uh0Var;
    }

    public void A(uzb uzbVar) {
        n(new tm6(uzbVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override
    public boolean a(tx6 tx6Var) {
        return this.k.a(tx6Var);
    }

    @Override
    public uzb h() {
        return this.k.h();
    }

    @Override
    public final tx6 i() {
        return this.k.i();
    }

    @Override
    public boolean j() {
        return this.k.j();
    }

    @Override
    public final void m(nac nacVar) {
        this.j = dkc.q(null);
        B();
    }

    @Override
    public void t(tx6 tx6Var) {
        this.k.t(tx6Var);
    }

    @Override
    public final j47 u(Integer num, j47 j47Var) {
        Void r1 = (Void) num;
        return z(j47Var);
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
    public final void x(Integer num, uh0 uh0Var, uzb uzbVar) {
        Void r1 = (Void) num;
        A(uzbVar);
    }

    public j47 z(j47 j47Var) {
        return j47Var;
    }
}
