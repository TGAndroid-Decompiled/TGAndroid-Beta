package defpackage;

import java.util.List;
public final class n18 implements xb4 {
    public zb4 a;
    public umb b;
    public boolean c;

    @Override
    public final int b(defpackage.yb4 r25, defpackage.p31 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n18.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        try {
            return g((td3) yb4Var);
        } catch (u88 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        umb umbVar = this.b;
        if (umbVar != null) {
            p18 p18Var = umbVar.a;
            q18 q18Var = p18Var.a;
            q18Var.a = (short) 0;
            q18Var.b = 0L;
            q18Var.c = (short) 0;
            q18Var.d = 0;
            q18Var.e = 0;
            p18Var.b.K(0);
            p18Var.c = -1;
            p18Var.e = false;
            if (j == 0) {
                umbVar.d(!umbVar.l);
            } else if (umbVar.h != 0) {
                long j3 = (umbVar.i * j2) / 1000000;
                umbVar.e = j3;
                r18 r18Var = umbVar.d;
                String str = lbf.a;
                r18Var.M0(j3);
                umbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.a = zb4Var;
    }

    public final boolean g(td3 td3Var) {
        boolean z;
        q18 q18Var = new q18();
        if (q18Var.a(td3Var, true) && (q18Var.a & 2) == 2) {
            int min = Math.min(q18Var.e, 8);
            r88 r88Var = new r88(min);
            td3Var.i(r88Var.a, 0, min, false);
            r88Var.N(0);
            if (r88Var.a() >= 5 && r88Var.A() == 127 && r88Var.C() == 1179402563) {
                this.b = new umb();
                return true;
            }
            r88Var.N(0);
            try {
                z = b6i.c(1, r88Var, true);
            } catch (u88 unused) {
                z = false;
            }
            if (z) {
                this.b = new umb();
            } else {
                r88Var.N(0);
                if (o48.e(r88Var, o48.o)) {
                    this.b = new umb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
