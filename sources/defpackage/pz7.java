package defpackage;

import java.util.List;
public final class pz7 implements bb4 {
    public db4 a;
    public wmb b;
    public boolean c;

    @Override
    public final int b(defpackage.cb4 r25, defpackage.e31 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz7.b(cb4, e31):int");
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        try {
            return g((yd3) cb4Var);
        } catch (v68 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        wmb wmbVar = this.b;
        if (wmbVar != null) {
            rz7 rz7Var = wmbVar.a;
            sz7 sz7Var = rz7Var.a;
            sz7Var.a = (short) 0;
            sz7Var.b = 0L;
            sz7Var.c = (short) 0;
            sz7Var.d = 0;
            sz7Var.e = 0;
            rz7Var.b.K(0);
            rz7Var.c = -1;
            rz7Var.e = false;
            if (j == 0) {
                wmbVar.d(!wmbVar.l);
            } else if (wmbVar.h != 0) {
                long j3 = (wmbVar.i * j2) / 1000000;
                wmbVar.e = j3;
                tz7 tz7Var = wmbVar.d;
                String str = nmc.a;
                tz7Var.T(j3);
                wmbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        this.a = db4Var;
    }

    public final boolean g(yd3 yd3Var) {
        boolean z;
        sz7 sz7Var = new sz7();
        if (sz7Var.a(yd3Var, true) && (sz7Var.a & 2) == 2) {
            int min = Math.min(sz7Var.e, 8);
            s68 s68Var = new s68(min);
            yd3Var.f(s68Var.a, 0, min, false);
            s68Var.N(0);
            if (s68Var.a() >= 5 && s68Var.A() == 127 && s68Var.C() == 1179402563) {
                this.b = new wmb();
                return true;
            }
            s68Var.N(0);
            try {
                z = def.c(1, s68Var, true);
            } catch (v68 unused) {
                z = false;
            }
            if (z) {
                this.b = new wmb();
            } else {
                s68Var.N(0);
                if (p28.e(s68Var, p28.o)) {
                    this.b = new wmb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final bb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
