package defpackage;

import java.util.List;
public final class ny7 implements la4 {
    public na4 a;
    public dlb b;
    public boolean c;

    @Override
    public final int b(defpackage.ma4 r25, defpackage.e31 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny7.b(ma4, e31):int");
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        try {
            return g((kd3) ma4Var);
        } catch (r58 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        dlb dlbVar = this.b;
        if (dlbVar != null) {
            py7 py7Var = dlbVar.a;
            qy7 qy7Var = py7Var.a;
            qy7Var.a = (short) 0;
            qy7Var.b = 0L;
            qy7Var.c = (short) 0;
            qy7Var.d = 0;
            qy7Var.e = 0;
            py7Var.b.K(0);
            py7Var.c = -1;
            py7Var.e = false;
            if (j == 0) {
                dlbVar.d(!dlbVar.l);
            } else if (dlbVar.h != 0) {
                long j3 = (dlbVar.i * j2) / 1000000;
                dlbVar.e = j3;
                ry7 ry7Var = dlbVar.d;
                String str = nkc.a;
                ry7Var.h0(j3);
                dlbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.a = na4Var;
    }

    public final boolean g(kd3 kd3Var) {
        boolean z;
        qy7 qy7Var = new qy7();
        if (qy7Var.a(kd3Var, true) && (qy7Var.a & 2) == 2) {
            int min = Math.min(qy7Var.e, 8);
            o58 o58Var = new o58(min);
            kd3Var.d(o58Var.a, 0, min, false);
            o58Var.N(0);
            if (o58Var.a() >= 5 && o58Var.A() == 127 && o58Var.C() == 1179402563) {
                this.b = new dlb();
                return true;
            }
            o58Var.N(0);
            try {
                z = zbf.c(1, o58Var, true);
            } catch (r58 unused) {
                z = false;
            }
            if (z) {
                this.b = new dlb();
            } else {
                o58Var.N(0);
                if (j18.e(o58Var, j18.o)) {
                    this.b = new dlb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
