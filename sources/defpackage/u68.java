package defpackage;

import java.util.List;
public final class u68 implements rf4 {
    public tf4 a;
    public wvb b;
    public boolean c;

    @Override
    public final int b(defpackage.sf4 r25, defpackage.u41 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        try {
            return g((vg3) sf4Var);
        } catch (be8 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        wvb wvbVar = this.b;
        if (wvbVar != null) {
            w68 w68Var = wvbVar.a;
            x68 x68Var = w68Var.a;
            x68Var.a = (short) 0;
            x68Var.b = 0L;
            x68Var.c = (short) 0;
            x68Var.d = 0;
            x68Var.e = 0;
            w68Var.b.K(0);
            w68Var.c = -1;
            w68Var.e = false;
            if (j == 0) {
                wvbVar.d(!wvbVar.l);
            } else if (wvbVar.h != 0) {
                long j3 = (wvbVar.i * j2) / 1000000;
                wvbVar.e = j3;
                y68 y68Var = wvbVar.d;
                String str = swc.a;
                y68Var.Z0(j3);
                wvbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.a = tf4Var;
    }

    public final boolean g(vg3 vg3Var) {
        boolean z;
        x68 x68Var = new x68();
        if (x68Var.a(vg3Var, true) && (x68Var.a & 2) == 2) {
            int min = Math.min(x68Var.e, 8);
            yd8 yd8Var = new yd8(min);
            vg3Var.h(yd8Var.a, 0, min, false);
            yd8Var.N(0);
            if (yd8Var.a() >= 5 && yd8Var.A() == 127 && yd8Var.C() == 1179402563) {
                this.b = new wvb();
                return true;
            }
            yd8Var.N(0);
            try {
                z = iqf.c(1, yd8Var, true);
            } catch (be8 unused) {
                z = false;
            }
            if (z) {
                this.b = new wvb();
            } else {
                yd8Var.N(0);
                if (v98.e(yd8Var, v98.o)) {
                    this.b = new wvb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
