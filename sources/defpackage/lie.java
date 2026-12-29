package defpackage;

import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
public final class lie extends ws2 {
    public fs6 d;
    public zq7 e;
    public kw4 f;
    public final g55 h;

    public lie(g55 g55Var, mef mefVar) {
        super(mefVar);
        this.h = g55Var;
    }

    @Override
    public final void C() {
        this.d.getClass();
        fs6 fs6Var = this.d;
        Objects.requireNonNull(fs6Var);
        ((mef) this.a).f(new sg3(fs6Var, (byte) 2), true);
    }

    @Override
    public final void I(n55 n55Var) {
        ((mef) this.a).f(new wf1(this, n55Var, (byte) 5), true);
    }

    @Override
    public final synchronized void e() {
        fs6 fs6Var = this.d;
        fs6Var.getClass();
        fs6Var.F0();
        super.e();
    }

    @Override
    public final int g() {
        int size;
        fs6 fs6Var = this.d;
        fs6Var.getClass();
        synchronized (fs6Var) {
            size = ((ArrayDeque) fs6Var.f).size();
        }
        return size;
    }

    @Override
    public final void j(final int i, final long j) {
        final kw4 kw4Var = this.f;
        kw4Var.getClass();
        this.e.getClass();
        ((mef) this.a).f(new lef() {
            @Override
            public final void run() {
                lie lieVar = lie.this;
                int i2 = i;
                kw4 kw4Var2 = kw4Var;
                long j2 = j;
                et4 et4Var = kw4Var2.a;
                n55 n55Var = new n55(i2, -1, et4Var.A, et4Var.B);
                fs6 fs6Var = lieVar.d;
                fs6Var.getClass();
                fs6Var.w(n55Var, j2);
                int i3 = kw4Var2.a.A;
                LinkedHashMap linkedHashMap = nb3.a;
                synchronized (nb3.class) {
                }
            }
        }, true);
    }

    @Override
    public final void n(kw4 kw4Var, boolean z) {
        this.f = kw4Var;
    }

    @Override
    public final void p(zq7 zq7Var) {
        this.e = zq7Var;
    }

    @Override
    public final void q(nf3 nf3Var) {
        this.d = new fs6(this.h, nf3Var, (mef) this.a);
    }
}
