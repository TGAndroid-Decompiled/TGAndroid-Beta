package defpackage;

import java.util.List;
public final class qz7 implements cb4 {
    public eb4 a;
    public zmb b;
    public boolean c;

    @Override
    public final int b(defpackage.db4 r25, defpackage.e31 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz7.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        try {
            return g((yd3) db4Var);
        } catch (w68 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        zmb zmbVar = this.b;
        if (zmbVar != null) {
            sz7 sz7Var = zmbVar.a;
            tz7 tz7Var = sz7Var.a;
            tz7Var.a = (short) 0;
            tz7Var.b = 0L;
            tz7Var.c = (short) 0;
            tz7Var.d = 0;
            tz7Var.e = 0;
            sz7Var.b.K(0);
            sz7Var.c = -1;
            sz7Var.e = false;
            if (j == 0) {
                zmbVar.d(!zmbVar.l);
            } else if (zmbVar.h != 0) {
                long j3 = (zmbVar.i * j2) / 1000000;
                zmbVar.e = j3;
                uz7 uz7Var = zmbVar.d;
                String str = pmc.a;
                uz7Var.T(j3);
                zmbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.a = eb4Var;
    }

    public final boolean g(yd3 yd3Var) {
        boolean z;
        tz7 tz7Var = new tz7();
        if (tz7Var.a(yd3Var, true) && (tz7Var.a & 2) == 2) {
            int min = Math.min(tz7Var.e, 8);
            t68 t68Var = new t68(min);
            yd3Var.f(t68Var.a, 0, min, false);
            t68Var.N(0);
            if (t68Var.a() >= 5 && t68Var.A() == 127 && t68Var.C() == 1179402563) {
                this.b = new zmb();
                return true;
            }
            t68Var.N(0);
            try {
                z = fef.c(1, t68Var, true);
            } catch (w68 unused) {
                z = false;
            }
            if (z) {
                this.b = new zmb();
            } else {
                t68Var.N(0);
                if (q28.e(t68Var, q28.o)) {
                    this.b = new zmb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
