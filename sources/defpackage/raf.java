package defpackage;
public abstract class raf extends sv2 {
    public final kj0 k;

    public raf(kj0 kj0Var) {
        this.k = kj0Var;
    }

    public void A(awd awdVar) {
        n(new iv6(awdVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override
    public boolean a(l67 l67Var) {
        return this.k.a(l67Var);
    }

    @Override
    public awd h() {
        return this.k.h();
    }

    @Override
    public final l67 i() {
        return this.k.i();
    }

    @Override
    public boolean j() {
        return this.k.j();
    }

    @Override
    public final void m(w6e w6eVar) {
        this.j = ghe.r(null);
        B();
    }

    @Override
    public void t(l67 l67Var) {
        this.k.t(l67Var);
    }

    @Override
    public final xc7 u(Integer num, xc7 xc7Var) {
        Void r1 = (Void) num;
        return z(xc7Var);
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
    public final void x(Integer num, kj0 kj0Var, awd awdVar) {
        Void r1 = (Void) num;
        A(awdVar);
    }

    public xc7 z(xc7 xc7Var) {
        return xc7Var;
    }
}
