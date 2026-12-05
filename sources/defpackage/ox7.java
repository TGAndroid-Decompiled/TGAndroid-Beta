package defpackage;

import java.util.List;
public final class ox7 implements ea4 {
    public ga4 a;
    public ekb b;
    public boolean c;

    @Override
    public final int b(defpackage.fa4 r25, defpackage.u21 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ox7.b(fa4, u21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        try {
            return g((bd3) fa4Var);
        } catch (o48 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        ekb ekbVar = this.b;
        if (ekbVar != null) {
            qx7 qx7Var = ekbVar.a;
            rx7 rx7Var = qx7Var.a;
            rx7Var.a = (short) 0;
            rx7Var.b = 0L;
            rx7Var.c = (short) 0;
            rx7Var.d = 0;
            rx7Var.e = 0;
            qx7Var.b.K(0);
            qx7Var.c = -1;
            qx7Var.e = false;
            if (j == 0) {
                ekbVar.d(!ekbVar.l);
            } else if (ekbVar.h != 0) {
                long j3 = (ekbVar.i * j2) / 1000000;
                ekbVar.e = j3;
                sx7 sx7Var = ekbVar.d;
                String str = wjc.a;
                sx7Var.p0(j3);
                ekbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.a = ga4Var;
    }

    public final boolean g(bd3 bd3Var) {
        boolean z;
        rx7 rx7Var = new rx7();
        if (rx7Var.a(bd3Var, true) && (rx7Var.a & 2) == 2) {
            int min = Math.min(rx7Var.e, 8);
            l48 l48Var = new l48(min);
            bd3Var.d(l48Var.a, 0, min, false);
            l48Var.N(0);
            if (l48Var.a() >= 5 && l48Var.A() == 127 && l48Var.C() == 1179402563) {
                this.b = new ekb();
                return true;
            }
            l48Var.N(0);
            try {
                z = hbf.c(1, l48Var, true);
            } catch (o48 unused) {
                z = false;
            }
            if (z) {
                this.b = new ekb();
            } else {
                l48Var.N(0);
                if (i08.e(l48Var, i08.o)) {
                    this.b = new ekb();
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
