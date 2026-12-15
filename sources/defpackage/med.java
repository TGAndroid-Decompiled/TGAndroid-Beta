package defpackage;
public abstract class med extends st2 {
    public final bi0 k;

    public med(bi0 bi0Var) {
        this.k = bi0Var;
    }

    public void A(l2c l2cVar) {
        n(new zo6(l2cVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override
    public boolean a(nz6 nz6Var) {
        return this.k.a(nz6Var);
    }

    @Override
    public l2c h() {
        return this.k.h();
    }

    @Override
    public final nz6 i() {
        return this.k.i();
    }

    @Override
    public boolean j() {
        return this.k.j();
    }

    @Override
    public final void m(fdc fdcVar) {
        this.j = smc.q(null);
        B();
    }

    @Override
    public void t(nz6 nz6Var) {
        this.k.t(nz6Var);
    }

    @Override
    public final c67 u(Integer num, c67 c67Var) {
        Void r1 = (Void) num;
        return z(c67Var);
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
    public final void x(Integer num, bi0 bi0Var, l2c l2cVar) {
        Void r1 = (Void) num;
        A(l2cVar);
    }

    public c67 z(c67 c67Var) {
        return c67Var;
    }
}
