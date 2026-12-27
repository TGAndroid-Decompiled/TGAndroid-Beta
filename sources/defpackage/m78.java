package defpackage;

import java.util.List;
public final class m78 implements mf4 {
    public of4 a;
    public nwb b;
    public boolean c;

    @Override
    public final int b(defpackage.nf4 r25, defpackage.q41 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m78.b(nf4, q41):int");
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        try {
            return g((pg3) nf4Var);
        } catch (we8 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        nwb nwbVar = this.b;
        if (nwbVar != null) {
            o78 o78Var = nwbVar.a;
            p78 p78Var = o78Var.a;
            p78Var.a = (short) 0;
            p78Var.b = 0L;
            p78Var.c = (short) 0;
            p78Var.d = 0;
            p78Var.e = 0;
            o78Var.b.K(0);
            o78Var.c = -1;
            o78Var.e = false;
            if (j == 0) {
                nwbVar.d(!nwbVar.l);
            } else if (nwbVar.h != 0) {
                long j3 = (nwbVar.i * j2) / 1000000;
                nwbVar.e = j3;
                q78 q78Var = nwbVar.d;
                String str = ghe.a;
                q78Var.a1(j3);
                nwbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.a = of4Var;
    }

    public final boolean g(pg3 pg3Var) {
        boolean z;
        p78 p78Var = new p78();
        if (p78Var.a(pg3Var, true) && (p78Var.a & 2) == 2) {
            int min = Math.min(p78Var.e, 8);
            te8 te8Var = new te8(min);
            pg3Var.e(te8Var.a, 0, min, false);
            te8Var.N(0);
            if (te8Var.a() >= 5 && te8Var.A() == 127 && te8Var.C() == 1179402563) {
                this.b = new nwb();
                return true;
            }
            te8Var.N(0);
            try {
                z = dbh.c(1, te8Var, true);
            } catch (we8 unused) {
                z = false;
            }
            if (z) {
                this.b = new nwb();
            } else {
                te8Var.N(0);
                if (oa8.e(te8Var, oa8.o)) {
                    this.b = new nwb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
