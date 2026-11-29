package defpackage;

import java.util.List;
public final class mt7 implements h94 {
    public j94 a;
    public vfb b;
    public boolean c;

    @Override
    public final int b(defpackage.i94 r25, defpackage.v21 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt7.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
        try {
            return g((kc3) i94Var);
        } catch (q08 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        vfb vfbVar = this.b;
        if (vfbVar != null) {
            ot7 ot7Var = vfbVar.a;
            pt7 pt7Var = ot7Var.a;
            pt7Var.a = (short) 0;
            pt7Var.b = 0L;
            pt7Var.c = (short) 0;
            pt7Var.d = 0;
            pt7Var.e = 0;
            ot7Var.b.K(0);
            ot7Var.c = -1;
            ot7Var.e = false;
            if (j == 0) {
                vfbVar.d(!vfbVar.l);
            } else if (vfbVar.h != 0) {
                long j3 = (vfbVar.i * j2) / 1000000;
                vfbVar.e = j3;
                qt7 qt7Var = vfbVar.d;
                String str = ifc.a;
                qt7Var.p0(j3);
                vfbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.a = j94Var;
    }

    public final boolean g(kc3 kc3Var) {
        boolean z;
        pt7 pt7Var = new pt7();
        if (pt7Var.a(kc3Var, true) && (pt7Var.a & 2) == 2) {
            int min = Math.min(pt7Var.e, 8);
            n08 n08Var = new n08(min);
            kc3Var.d(n08Var.a, 0, min, false);
            n08Var.N(0);
            if (n08Var.a() >= 5 && n08Var.A() == 127 && n08Var.C() == 1179402563) {
                this.b = new vfb();
                return true;
            }
            n08Var.N(0);
            try {
                z = d6f.c(1, n08Var, true);
            } catch (q08 unused) {
                z = false;
            }
            if (z) {
                this.b = new vfb();
            } else {
                n08Var.N(0);
                if (hw7.e(n08Var, hw7.o)) {
                    this.b = new vfb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
