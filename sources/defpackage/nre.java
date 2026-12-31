package defpackage;

import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
public final class nre extends gr2 {
    public mo6 d;
    public um7 e;
    public ut4 f;
    public final m25 h;

    public nre(m25 m25Var, pmf pmfVar) {
        super(pmfVar);
        this.h = m25Var;
    }

    @Override
    public final void C() {
        this.d.getClass();
        mo6 mo6Var = this.d;
        Objects.requireNonNull(mo6Var);
        ((pmf) this.a).f(new bf3(mo6Var, (byte) 2), true);
    }

    @Override
    public final void E(t25 t25Var) {
        ((pmf) this.a).f(new hf1(this, t25Var, (byte) 5), true);
    }

    @Override
    public final synchronized void e() {
        mo6 mo6Var = this.d;
        mo6Var.getClass();
        mo6Var.t0();
        super.e();
    }

    @Override
    public final int g() {
        int size;
        mo6 mo6Var = this.d;
        mo6Var.getClass();
        synchronized (mo6Var) {
            size = ((ArrayDeque) mo6Var.f).size();
        }
        return size;
    }

    @Override
    public final void j(final int i, final long j) {
        final ut4 ut4Var = this.f;
        ut4Var.getClass();
        this.e.getClass();
        ((pmf) this.a).f(new omf() {
            @Override
            public final void run() {
                nre nreVar = nre.this;
                int i2 = i;
                ut4 ut4Var2 = ut4Var;
                long j2 = j;
                qq4 qq4Var = ut4Var2.a;
                t25 t25Var = new t25(i2, -1, qq4Var.A, qq4Var.B);
                mo6 mo6Var = nreVar.d;
                mo6Var.getClass();
                mo6Var.z(t25Var, j2);
                int i3 = ut4Var2.a.A;
                LinkedHashMap linkedHashMap = y93.a;
                synchronized (y93.class) {
                }
            }
        }, true);
    }

    @Override
    public final void n(ut4 ut4Var, boolean z) {
        this.f = ut4Var;
    }

    @Override
    public final void p(um7 um7Var) {
        this.e = um7Var;
    }

    @Override
    public final void q(wd3 wd3Var) {
        this.d = new mo6(this.h, wd3Var, (pmf) this.a);
    }
}
