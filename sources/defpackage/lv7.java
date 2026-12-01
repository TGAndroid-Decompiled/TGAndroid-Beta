package defpackage;

import java.util.List;
public final class lv7 implements k94 {
    public m94 a;
    public uhb b;
    public boolean c;

    @Override
    public final int b(defpackage.l94 r25, defpackage.h21 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv7.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        try {
            return g((ic3) l94Var);
        } catch (m28 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        uhb uhbVar = this.b;
        if (uhbVar != null) {
            nv7 nv7Var = uhbVar.a;
            ov7 ov7Var = nv7Var.a;
            ov7Var.a = (short) 0;
            ov7Var.b = 0L;
            ov7Var.c = (short) 0;
            ov7Var.d = 0;
            ov7Var.e = 0;
            nv7Var.b.K(0);
            nv7Var.c = -1;
            nv7Var.e = false;
            if (j == 0) {
                uhbVar.d(!uhbVar.l);
            } else if (uhbVar.h != 0) {
                long j3 = (uhbVar.i * j2) / 1000000;
                uhbVar.e = j3;
                pv7 pv7Var = uhbVar.d;
                String str = ghc.a;
                pv7Var.n0(j3);
                uhbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        mr5 mr5Var = or5.b;
        return zd9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.a = m94Var;
    }

    public final boolean g(ic3 ic3Var) {
        boolean z;
        ov7 ov7Var = new ov7();
        if (ov7Var.a(ic3Var, true) && (ov7Var.a & 2) == 2) {
            int min = Math.min(ov7Var.e, 8);
            j28 j28Var = new j28(min);
            ic3Var.d(j28Var.a, 0, min, false);
            j28Var.N(0);
            if (j28Var.a() >= 5 && j28Var.A() == 127 && j28Var.C() == 1179402563) {
                this.b = new uhb();
                return true;
            }
            j28Var.N(0);
            try {
                z = l8f.c(1, j28Var, true);
            } catch (m28 unused) {
                z = false;
            }
            if (z) {
                this.b = new uhb();
            } else {
                j28Var.N(0);
                if (gy7.e(j28Var, gy7.o)) {
                    this.b = new uhb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
