package defpackage;

import java.util.List;
public final class az7 implements ma4 {
    public oa4 a;
    public ilb b;
    public boolean c;

    @Override
    public final int b(defpackage.na4 r25, defpackage.e31 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az7.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
        try {
            return g((md3) na4Var);
        } catch (c68 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        ilb ilbVar = this.b;
        if (ilbVar != null) {
            cz7 cz7Var = ilbVar.a;
            dz7 dz7Var = cz7Var.a;
            dz7Var.a = (short) 0;
            dz7Var.b = 0L;
            dz7Var.c = (short) 0;
            dz7Var.d = 0;
            dz7Var.e = 0;
            cz7Var.b.K(0);
            cz7Var.c = -1;
            cz7Var.e = false;
            if (j == 0) {
                ilbVar.d(!ilbVar.l);
            } else if (ilbVar.h != 0) {
                long j3 = (ilbVar.i * j2) / 1000000;
                ilbVar.e = j3;
                ez7 ez7Var = ilbVar.d;
                String str = wkc.a;
                ez7Var.f0(j3);
                ilbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.a = oa4Var;
    }

    public final boolean g(md3 md3Var) {
        boolean z;
        dz7 dz7Var = new dz7();
        if (dz7Var.a(md3Var, true) && (dz7Var.a & 2) == 2) {
            int min = Math.min(dz7Var.e, 8);
            z58 z58Var = new z58(min);
            md3Var.d(z58Var.a, 0, min, false);
            z58Var.N(0);
            if (z58Var.a() >= 5 && z58Var.A() == 127 && z58Var.C() == 1179402563) {
                this.b = new ilb();
                return true;
            }
            z58Var.N(0);
            try {
                z = hcf.c(1, z58Var, true);
            } catch (c68 unused) {
                z = false;
            }
            if (z) {
                this.b = new ilb();
            } else {
                z58Var.N(0);
                if (u18.e(z58Var, u18.o)) {
                    this.b = new ilb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
