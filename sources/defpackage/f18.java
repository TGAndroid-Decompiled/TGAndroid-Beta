package defpackage;

import java.util.List;
public final class f18 implements za4 {
    public bb4 a;
    public apb b;
    public boolean c;

    @Override
    public final int b(defpackage.ab4 r25, defpackage.b31 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f18.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        try {
            return g((sd3) ab4Var);
        } catch (p88 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        apb apbVar = this.b;
        if (apbVar != null) {
            h18 h18Var = apbVar.a;
            i18 i18Var = h18Var.a;
            i18Var.a = (short) 0;
            i18Var.b = 0L;
            i18Var.c = (short) 0;
            i18Var.d = 0;
            i18Var.e = 0;
            h18Var.b.K(0);
            h18Var.c = -1;
            h18Var.e = false;
            if (j == 0) {
                apbVar.d(!apbVar.l);
            } else if (apbVar.h != 0) {
                long j3 = (apbVar.i * j2) / 1000000;
                apbVar.e = j3;
                j18 j18Var = apbVar.d;
                String str = spc.a;
                j18Var.S(j3);
                apbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.a = bb4Var;
    }

    public final boolean g(sd3 sd3Var) {
        boolean z;
        i18 i18Var = new i18();
        if (i18Var.a(sd3Var, true) && (i18Var.a & 2) == 2) {
            int min = Math.min(i18Var.e, 8);
            m88 m88Var = new m88(min);
            sd3Var.d(m88Var.a, 0, min, false);
            m88Var.N(0);
            if (m88Var.a() >= 5 && m88Var.A() == 127 && m88Var.C() == 1179402563) {
                this.b = new apb();
                return true;
            }
            m88Var.N(0);
            try {
                z = mhf.c(1, m88Var, true);
            } catch (p88 unused) {
                z = false;
            }
            if (z) {
                this.b = new apb();
            } else {
                m88Var.N(0);
                if (f48.e(m88Var, f48.o)) {
                    this.b = new apb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
