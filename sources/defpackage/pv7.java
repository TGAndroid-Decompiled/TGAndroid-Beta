package defpackage;

import java.util.List;
public final class pv7 implements k94 {
    public m94 a;
    public yhb b;
    public boolean c;

    @Override
    public final int b(defpackage.l94 r25, defpackage.h21 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv7.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        try {
            return g((ic3) l94Var);
        } catch (q28 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        yhb yhbVar = this.b;
        if (yhbVar != null) {
            rv7 rv7Var = yhbVar.a;
            sv7 sv7Var = rv7Var.a;
            sv7Var.a = (short) 0;
            sv7Var.b = 0L;
            sv7Var.c = (short) 0;
            sv7Var.d = 0;
            sv7Var.e = 0;
            rv7Var.b.K(0);
            rv7Var.c = -1;
            rv7Var.e = false;
            if (j == 0) {
                yhbVar.d(!yhbVar.l);
            } else if (yhbVar.h != 0) {
                long j3 = (yhbVar.i * j2) / 1000000;
                yhbVar.e = j3;
                tv7 tv7Var = yhbVar.d;
                String str = mhc.a;
                tv7Var.n0(j3);
                yhbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.a = m94Var;
    }

    public final boolean g(ic3 ic3Var) {
        boolean z;
        sv7 sv7Var = new sv7();
        if (sv7Var.a(ic3Var, true) && (sv7Var.a & 2) == 2) {
            int min = Math.min(sv7Var.e, 8);
            n28 n28Var = new n28(min);
            ic3Var.d(n28Var.a, 0, min, false);
            n28Var.N(0);
            if (n28Var.a() >= 5 && n28Var.A() == 127 && n28Var.C() == 1179402563) {
                this.b = new yhb();
                return true;
            }
            n28Var.N(0);
            try {
                z = p8f.c(1, n28Var, true);
            } catch (q28 unused) {
                z = false;
            }
            if (z) {
                this.b = new yhb();
            } else {
                n28Var.N(0);
                if (ky7.e(n28Var, ky7.o)) {
                    this.b = new yhb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
