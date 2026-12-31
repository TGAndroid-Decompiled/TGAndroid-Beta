package defpackage;
public abstract class lcg extends or2 {
    public final li0 k;

    public lcg(li0 li0Var) {
        this.k = li0Var;
    }

    public void A(zye zyeVar) {
        n(new em6(zyeVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override
    public boolean a(ww6 ww6Var) {
        return this.k.a(ww6Var);
    }

    @Override
    public zye h() {
        return this.k.h();
    }

    @Override
    public final ww6 i() {
        return this.k.i();
    }

    @Override
    public boolean j() {
        return this.k.j();
    }

    @Override
    public final void m(l9f l9fVar) {
        this.j = pjf.r(null);
        B();
    }

    @Override
    public void t(ww6 ww6Var) {
        this.k.t(ww6Var);
    }

    @Override
    public final k37 u(Integer num, k37 k37Var) {
        Void r1 = (Void) num;
        return z(k37Var);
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
    public final void x(Integer num, li0 li0Var, zye zyeVar) {
        Void r1 = (Void) num;
        A(zyeVar);
    }

    public k37 z(k37 k37Var) {
        return k37Var;
    }
}
