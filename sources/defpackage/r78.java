package defpackage;

import java.util.List;
public final class r78 implements tf4 {
    public vf4 a;
    public uwb b;
    public boolean c;

    @Override
    public final int b(defpackage.uf4 r25, defpackage.w41 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r78.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        try {
            return g((xg3) uf4Var);
        } catch (bf8 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        uwb uwbVar = this.b;
        if (uwbVar != null) {
            t78 t78Var = uwbVar.a;
            u78 u78Var = t78Var.a;
            u78Var.a = (short) 0;
            u78Var.b = 0L;
            u78Var.c = (short) 0;
            u78Var.d = 0;
            u78Var.e = 0;
            t78Var.b.K(0);
            t78Var.c = -1;
            t78Var.e = false;
            if (j == 0) {
                uwbVar.d(!uwbVar.l);
            } else if (uwbVar.h != 0) {
                long j3 = (uwbVar.i * j2) / 1000000;
                uwbVar.e = j3;
                v78 v78Var = uwbVar.d;
                String str = ayc.a;
                v78Var.a1(j3);
                uwbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.a = vf4Var;
    }

    public final boolean g(xg3 xg3Var) {
        boolean z;
        u78 u78Var = new u78();
        if (u78Var.a(xg3Var, true) && (u78Var.a & 2) == 2) {
            int min = Math.min(u78Var.e, 8);
            ye8 ye8Var = new ye8(min);
            xg3Var.h(ye8Var.a, 0, min, false);
            ye8Var.N(0);
            if (ye8Var.a() >= 5 && ye8Var.A() == 127 && ye8Var.C() == 1179402563) {
                this.b = new uwb();
                return true;
            }
            ye8Var.N(0);
            try {
                z = prf.c(1, ye8Var, true);
            } catch (bf8 unused) {
                z = false;
            }
            if (z) {
                this.b = new uwb();
            } else {
                ye8Var.N(0);
                if (sa8.e(ye8Var, sa8.o)) {
                    this.b = new uwb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
