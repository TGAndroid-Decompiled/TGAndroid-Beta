package defpackage;

import java.util.List;
public final class fw7 implements fa4 {
    public ha4 a;
    public rib b;
    public boolean c;

    @Override
    public final int b(defpackage.ga4 r25, defpackage.u21 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw7.b(ga4, u21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        try {
            return g((cd3) ga4Var);
        } catch (g38 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        rib ribVar = this.b;
        if (ribVar != null) {
            hw7 hw7Var = ribVar.a;
            iw7 iw7Var = hw7Var.a;
            iw7Var.a = (short) 0;
            iw7Var.b = 0L;
            iw7Var.c = (short) 0;
            iw7Var.d = 0;
            iw7Var.e = 0;
            hw7Var.b.K(0);
            hw7Var.c = -1;
            hw7Var.e = false;
            if (j == 0) {
                ribVar.d(!ribVar.l);
            } else if (ribVar.h != 0) {
                long j3 = (ribVar.i * j2) / 1000000;
                ribVar.e = j3;
                jw7 jw7Var = ribVar.d;
                String str = hic.a;
                jw7Var.p0(j3);
                ribVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.a = ha4Var;
    }

    public final boolean g(cd3 cd3Var) {
        boolean z;
        iw7 iw7Var = new iw7();
        if (iw7Var.a(cd3Var, true) && (iw7Var.a & 2) == 2) {
            int min = Math.min(iw7Var.e, 8);
            d38 d38Var = new d38(min);
            cd3Var.d(d38Var.a, 0, min, false);
            d38Var.N(0);
            if (d38Var.a() >= 5 && d38Var.A() == 127 && d38Var.C() == 1179402563) {
                this.b = new rib();
                return true;
            }
            d38Var.N(0);
            try {
                z = o9f.c(1, d38Var, true);
            } catch (g38 unused) {
                z = false;
            }
            if (z) {
                this.b = new rib();
            } else {
                d38Var.N(0);
                if (az7.e(d38Var, az7.o)) {
                    this.b = new rib();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
