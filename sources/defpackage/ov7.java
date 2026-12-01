package defpackage;

import java.util.List;
public final class ov7 implements l94 {
    public n94 a;
    public xhb b;
    public boolean c;

    @Override
    public final int b(defpackage.m94 r25, defpackage.h21 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov7.b(m94, h21):int");
    }

    @Override
    public final boolean c(m94 m94Var) {
        try {
            return g((ic3) m94Var);
        } catch (p28 unused) {
            return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        xhb xhbVar = this.b;
        if (xhbVar != null) {
            qv7 qv7Var = xhbVar.a;
            rv7 rv7Var = qv7Var.a;
            rv7Var.a = (short) 0;
            rv7Var.b = 0L;
            rv7Var.c = (short) 0;
            rv7Var.d = 0;
            rv7Var.e = 0;
            qv7Var.b.K(0);
            qv7Var.c = -1;
            qv7Var.e = false;
            if (j == 0) {
                xhbVar.d(!xhbVar.l);
            } else if (xhbVar.h != 0) {
                long j3 = (xhbVar.i * j2) / 1000000;
                xhbVar.e = j3;
                sv7 sv7Var = xhbVar.d;
                String str = jhc.a;
                sv7Var.n0(j3);
                xhbVar.h = (byte) 2;
            }
        }
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.a = n94Var;
    }

    public final boolean g(ic3 ic3Var) {
        boolean z;
        rv7 rv7Var = new rv7();
        if (rv7Var.a(ic3Var, true) && (rv7Var.a & 2) == 2) {
            int min = Math.min(rv7Var.e, 8);
            m28 m28Var = new m28(min);
            ic3Var.d(m28Var.a, 0, min, false);
            m28Var.N(0);
            if (m28Var.a() >= 5 && m28Var.A() == 127 && m28Var.C() == 1179402563) {
                this.b = new xhb();
                return true;
            }
            m28Var.N(0);
            try {
                z = o8f.c(1, m28Var, true);
            } catch (p28 unused) {
                z = false;
            }
            if (z) {
                this.b = new xhb();
            } else {
                m28Var.N(0);
                if (jy7.e(m28Var, jy7.o)) {
                    this.b = new xhb();
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
