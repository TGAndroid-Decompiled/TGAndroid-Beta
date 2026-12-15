package defpackage;

import java.util.List;
public final class mz7 implements za4 {
    public bb4 a;
    public pmb b;
    public boolean c;

    @Override
    public final int b(defpackage.ab4 r25, defpackage.e31 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz7.b(ab4, e31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        try {
            return g((yd3) ab4Var);
        } catch (s68 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        pmb pmbVar = this.b;
        if (pmbVar != null) {
            oz7 oz7Var = pmbVar.a;
            pz7 pz7Var = oz7Var.a;
            pz7Var.a = (short) 0;
            pz7Var.b = 0L;
            pz7Var.c = (short) 0;
            pz7Var.d = 0;
            pz7Var.e = 0;
            oz7Var.b.K(0);
            oz7Var.c = -1;
            oz7Var.e = false;
            if (j == 0) {
                pmbVar.d(!pmbVar.l);
            } else if (pmbVar.h != 0) {
                long j3 = (pmbVar.i * j2) / 1000000;
                pmbVar.e = j3;
                qz7 qz7Var = pmbVar.d;
                String str = gmc.a;
                qz7Var.T(j3);
                pmbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.a = bb4Var;
    }

    public final boolean g(yd3 yd3Var) {
        boolean z;
        pz7 pz7Var = new pz7();
        if (pz7Var.a(yd3Var, true) && (pz7Var.a & 2) == 2) {
            int min = Math.min(pz7Var.e, 8);
            p68 p68Var = new p68(min);
            yd3Var.f(p68Var.a, 0, min, false);
            p68Var.N(0);
            if (p68Var.a() >= 5 && p68Var.A() == 127 && p68Var.C() == 1179402563) {
                this.b = new pmb();
                return true;
            }
            p68Var.N(0);
            try {
                z = tdf.c(1, p68Var, true);
            } catch (s68 unused) {
                z = false;
            }
            if (z) {
                this.b = new pmb();
            } else {
                p68Var.N(0);
                if (l28.e(p68Var, l28.o)) {
                    this.b = new pmb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
