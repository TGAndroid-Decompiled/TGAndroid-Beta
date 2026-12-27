package defpackage;

import java.util.List;
public final class q5b implements mf4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public of4 f;
    public z5e g;

    public q5b(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(nf4 nf4Var, q41 q41Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            dld.a();
            return 0;
        }
        z5e z5eVar = this.g;
        z5eVar.getClass();
        int f = z5eVar.f(nf4Var, 1024, true);
        if (f == -1) {
            this.e = (byte) 2;
            this.g.a(0L, 1, this.d, 0, null);
            this.d = 0;
            return 0;
        }
        this.d += f;
        return 0;
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        te8 te8Var = new te8(i);
        ((pg3) nf4Var).e(te8Var.a, 0, i, false);
        if (te8Var.H() == i2) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j != 0 && this.e != 1) {
            return;
        }
        this.e = (byte) 1;
        this.d = 0;
    }

    @Override
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.f = of4Var;
        z5e E0 = of4Var.E0(1024, 4);
        this.g = E0;
        bx4 bx4Var = new bx4();
        String str = this.c;
        bx4Var.r = vt7.n(str);
        bx4Var.s = vt7.n(str);
        ayb.t(bx4Var, E0);
        this.f.S();
        this.f.F0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
