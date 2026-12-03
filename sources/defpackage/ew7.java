package defpackage;

import java.util.List;
public final class ew7 implements ea4 {
    public ga4 a;
    public qib b;
    public boolean c;

    @Override
    public final int b(defpackage.fa4 r25, defpackage.t21 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew7.b(fa4, t21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        try {
            return g((bd3) fa4Var);
        } catch (f38 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        qib qibVar = this.b;
        if (qibVar != null) {
            gw7 gw7Var = qibVar.a;
            hw7 hw7Var = gw7Var.a;
            hw7Var.a = (short) 0;
            hw7Var.b = 0L;
            hw7Var.c = (short) 0;
            hw7Var.d = 0;
            hw7Var.e = 0;
            gw7Var.b.K(0);
            gw7Var.c = -1;
            gw7Var.e = false;
            if (j == 0) {
                qibVar.d(!qibVar.l);
            } else if (qibVar.h != 0) {
                long j3 = (qibVar.i * j2) / 1000000;
                qibVar.e = j3;
                iw7 iw7Var = qibVar.d;
                String str = gic.a;
                iw7Var.p0(j3);
                qibVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.a = ga4Var;
    }

    public final boolean g(bd3 bd3Var) {
        boolean z;
        hw7 hw7Var = new hw7();
        if (hw7Var.a(bd3Var, true) && (hw7Var.a & 2) == 2) {
            int min = Math.min(hw7Var.e, 8);
            c38 c38Var = new c38(min);
            bd3Var.d(c38Var.a, 0, min, false);
            c38Var.N(0);
            if (c38Var.a() >= 5 && c38Var.A() == 127 && c38Var.C() == 1179402563) {
                this.b = new qib();
                return true;
            }
            c38Var.N(0);
            try {
                z = o9f.c(1, c38Var, true);
            } catch (f38 unused) {
                z = false;
            }
            if (z) {
                this.b = new qib();
            } else {
                c38Var.N(0);
                if (zy7.e(c38Var, zy7.o)) {
                    this.b = new qib();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
