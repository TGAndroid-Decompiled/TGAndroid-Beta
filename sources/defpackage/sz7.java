package defpackage;

import java.util.List;
public final class sz7 implements cb4 {
    public eb4 a;
    public bnb b;
    public boolean c;

    @Override
    public final int b(defpackage.db4 r25, defpackage.e31 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz7.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        try {
            return g((yd3) db4Var);
        } catch (y68 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        bnb bnbVar = this.b;
        if (bnbVar != null) {
            uz7 uz7Var = bnbVar.a;
            vz7 vz7Var = uz7Var.a;
            vz7Var.a = (short) 0;
            vz7Var.b = 0L;
            vz7Var.c = (short) 0;
            vz7Var.d = 0;
            vz7Var.e = 0;
            uz7Var.b.K(0);
            uz7Var.c = -1;
            uz7Var.e = false;
            if (j == 0) {
                bnbVar.d(!bnbVar.l);
            } else if (bnbVar.h != 0) {
                long j3 = (bnbVar.i * j2) / 1000000;
                bnbVar.e = j3;
                wz7 wz7Var = bnbVar.d;
                String str = smc.a;
                wz7Var.T(j3);
                bnbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.a = eb4Var;
    }

    public final boolean g(yd3 yd3Var) {
        boolean z;
        vz7 vz7Var = new vz7();
        if (vz7Var.a(yd3Var, true) && (vz7Var.a & 2) == 2) {
            int min = Math.min(vz7Var.e, 8);
            v68 v68Var = new v68(min);
            yd3Var.f(v68Var.a, 0, min, false);
            v68Var.N(0);
            if (v68Var.a() >= 5 && v68Var.A() == 127 && v68Var.C() == 1179402563) {
                this.b = new bnb();
                return true;
            }
            v68Var.N(0);
            try {
                z = hef.c(1, v68Var, true);
            } catch (y68 unused) {
                z = false;
            }
            if (z) {
                this.b = new bnb();
            } else {
                v68Var.N(0);
                if (t28.e(v68Var, t28.o)) {
                    this.b = new bnb();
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
