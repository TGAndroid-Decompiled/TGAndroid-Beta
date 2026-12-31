package defpackage;

import java.util.List;
public final class fx7 implements w94 {
    public y94 a;
    public lfb b;
    public boolean c;

    @Override
    public final int b(defpackage.x94 r25, defpackage.d31 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx7.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        try {
            return g((ec3) x94Var);
        } catch (k48 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        lfb lfbVar = this.b;
        if (lfbVar != null) {
            hx7 hx7Var = lfbVar.a;
            ix7 ix7Var = hx7Var.a;
            ix7Var.a = (short) 0;
            ix7Var.b = 0L;
            ix7Var.c = (short) 0;
            ix7Var.d = 0;
            ix7Var.e = 0;
            hx7Var.b.K(0);
            hx7Var.c = -1;
            hx7Var.e = false;
            if (j == 0) {
                lfbVar.d(!lfbVar.l);
            } else if (lfbVar.h != 0) {
                long j3 = (lfbVar.i * j2) / 1000000;
                lfbVar.e = j3;
                jx7 jx7Var = lfbVar.d;
                String str = pjf.a;
                jx7Var.v(j3);
                lfbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.a = y94Var;
    }

    public final boolean g(ec3 ec3Var) {
        boolean z;
        ix7 ix7Var = new ix7();
        if (ix7Var.a(ec3Var, true) && (ix7Var.a & 2) == 2) {
            int min = Math.min(ix7Var.e, 8);
            h48 h48Var = new h48(min);
            ec3Var.f(h48Var.a, 0, min, false);
            h48Var.N(0);
            if (h48Var.a() >= 5 && h48Var.A() == 127 && h48Var.C() == 1179402563) {
                this.b = new lfb();
                return true;
            }
            h48Var.N(0);
            try {
                z = tei.c(1, h48Var, true);
            } catch (k48 unused) {
                z = false;
            }
            if (z) {
                this.b = new lfb();
            } else {
                h48Var.N(0);
                if (e08.e(h48Var, e08.o)) {
                    this.b = new lfb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
