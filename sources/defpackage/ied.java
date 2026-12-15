package defpackage;
public abstract class ied extends st2 {
    public final bi0 k;

    public ied(bi0 bi0Var) {
        this.k = bi0Var;
    }

    public void A(h2c h2cVar) {
        n(new wo6(h2cVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override
    public boolean a(kz6 kz6Var) {
        return this.k.a(kz6Var);
    }

    @Override
    public h2c h() {
        return this.k.h();
    }

    @Override
    public final kz6 i() {
        return this.k.i();
    }

    @Override
    public boolean j() {
        return this.k.j();
    }

    @Override
    public final void m(bdc bdcVar) {
        this.j = nmc.q(null);
        B();
    }

    @Override
    public void t(kz6 kz6Var) {
        this.k.t(kz6Var);
    }

    @Override
    public final z57 u(Integer num, z57 z57Var) {
        Void r1 = (Void) num;
        return z(z57Var);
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
    public final void x(Integer num, bi0 bi0Var, h2c h2cVar) {
        Void r1 = (Void) num;
        A(h2cVar);
    }

    public z57 z(z57 z57Var) {
        return z57Var;
    }
}
