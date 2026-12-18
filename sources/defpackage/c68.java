package defpackage;

import java.util.List;
public final class c68 implements pe4 {
    public re4 a;
    public tub b;
    public boolean c;

    @Override
    public final int b(defpackage.qe4 r25, defpackage.w31 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c68.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        try {
            return g((tf3) qe4Var);
        } catch (md8 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        tub tubVar = this.b;
        if (tubVar != null) {
            e68 e68Var = tubVar.a;
            f68 f68Var = e68Var.a;
            f68Var.a = (short) 0;
            f68Var.b = 0L;
            f68Var.c = (short) 0;
            f68Var.d = 0;
            f68Var.e = 0;
            e68Var.b.K(0);
            e68Var.c = -1;
            e68Var.e = false;
            if (j == 0) {
                tubVar.d(!tubVar.l);
            } else if (tubVar.h != 0) {
                long j3 = (tubVar.i * j2) / 1000000;
                tubVar.e = j3;
                g68 g68Var = tubVar.d;
                String str = ovc.a;
                g68Var.m1(j3);
                tubVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.a = re4Var;
    }

    public final boolean g(tf3 tf3Var) {
        boolean z;
        f68 f68Var = new f68();
        if (f68Var.a(tf3Var, true) && (f68Var.a & 2) == 2) {
            int min = Math.min(f68Var.e, 8);
            jd8 jd8Var = new jd8(min);
            tf3Var.l(jd8Var.a, 0, min, false);
            jd8Var.N(0);
            if (jd8Var.a() >= 5 && jd8Var.A() == 127 && jd8Var.C() == 1179402563) {
                this.b = new tub();
                return true;
            }
            jd8Var.N(0);
            try {
                z = cpf.c(1, jd8Var, true);
            } catch (md8 unused) {
                z = false;
            }
            if (z) {
                this.b = new tub();
            } else {
                jd8Var.N(0);
                if (d98.e(jd8Var, d98.o)) {
                    this.b = new tub();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
