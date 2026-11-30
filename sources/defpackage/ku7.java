package defpackage;

import java.util.List;
public final class ku7 implements p84 {
    public r84 a;
    public sgb b;
    public boolean c;

    @Override
    public final int b(defpackage.q84 r25, defpackage.w11 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku7.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
        try {
            return g((ob3) q84Var);
        } catch (l18 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        sgb sgbVar = this.b;
        if (sgbVar != null) {
            mu7 mu7Var = sgbVar.a;
            nu7 nu7Var = mu7Var.a;
            nu7Var.a = (short) 0;
            nu7Var.b = 0L;
            nu7Var.c = (short) 0;
            nu7Var.d = 0;
            nu7Var.e = 0;
            mu7Var.b.K(0);
            mu7Var.c = -1;
            mu7Var.e = false;
            if (j == 0) {
                sgbVar.d(!sgbVar.l);
            } else if (sgbVar.h != 0) {
                long j3 = (sgbVar.i * j2) / 1000000;
                sgbVar.e = j3;
                ou7 ou7Var = sgbVar.d;
                String str = egc.a;
                ou7Var.p0(j3);
                sgbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.a = r84Var;
    }

    public final boolean g(ob3 ob3Var) {
        boolean z;
        nu7 nu7Var = new nu7();
        if (nu7Var.a(ob3Var, true) && (nu7Var.a & 2) == 2) {
            int min = Math.min(nu7Var.e, 8);
            i18 i18Var = new i18(min);
            ob3Var.d(i18Var.a, 0, min, false);
            i18Var.N(0);
            if (i18Var.a() >= 5 && i18Var.A() == 127 && i18Var.C() == 1179402563) {
                this.b = new sgb();
                return true;
            }
            i18Var.N(0);
            try {
                z = k7f.c(1, i18Var, true);
            } catch (l18 unused) {
                z = false;
            }
            if (z) {
                this.b = new sgb();
            } else {
                i18Var.N(0);
                if (fx7.e(i18Var, fx7.o)) {
                    this.b = new sgb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
