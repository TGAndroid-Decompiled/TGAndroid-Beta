package defpackage;

import java.util.List;
public final class ct7 implements n84 {
    public p84 a;
    public lfb b;
    public boolean c;

    @Override
    public final int b(defpackage.o84 r25, defpackage.w11 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct7.b(o84, w11):int");
    }

    @Override
    public final boolean c(o84 o84Var) {
        try {
            return g((lb3) o84Var);
        } catch (e08 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        lfb lfbVar = this.b;
        if (lfbVar != null) {
            et7 et7Var = lfbVar.a;
            ft7 ft7Var = et7Var.a;
            ft7Var.a = (short) 0;
            ft7Var.b = 0L;
            ft7Var.c = (short) 0;
            ft7Var.d = 0;
            ft7Var.e = 0;
            et7Var.b.K(0);
            et7Var.c = -1;
            et7Var.e = false;
            if (j == 0) {
                lfbVar.d(!lfbVar.l);
            } else if (lfbVar.h != 0) {
                long j3 = (lfbVar.i * j2) / 1000000;
                lfbVar.e = j3;
                gt7 gt7Var = lfbVar.d;
                String str = xec.a;
                gt7Var.p0(j3);
                lfbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.a = p84Var;
    }

    public final boolean g(lb3 lb3Var) {
        boolean z;
        ft7 ft7Var = new ft7();
        if (ft7Var.a(lb3Var, true) && (ft7Var.a & 2) == 2) {
            int min = Math.min(ft7Var.e, 8);
            b08 b08Var = new b08(min);
            lb3Var.d(b08Var.a, 0, min, false);
            b08Var.N(0);
            if (b08Var.a() >= 5 && b08Var.A() == 127 && b08Var.C() == 1179402563) {
                this.b = new lfb();
                return true;
            }
            b08Var.N(0);
            try {
                z = r5f.c(1, b08Var, true);
            } catch (e08 unused) {
                z = false;
            }
            if (z) {
                this.b = new lfb();
            } else {
                b08Var.N(0);
                if (yv7.e(b08Var, yv7.o)) {
                    this.b = new lfb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
