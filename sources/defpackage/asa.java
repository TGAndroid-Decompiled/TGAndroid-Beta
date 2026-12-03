package defpackage;

import java.util.List;
public final class asa implements ea4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public ga4 f;
    public u7c g;

    public asa(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(fa4 fa4Var, t21 t21Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            jnb.c();
            return 0;
        }
        u7c u7cVar = this.g;
        u7cVar.getClass();
        int f = u7cVar.f(fa4Var, 1024, true);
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
    public final boolean c(fa4 fa4Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        c38 c38Var = new c38(i);
        ((bd3) fa4Var).d(c38Var.a, 0, i, false);
        if (c38Var.H() == i2) {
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
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
        u7c e0 = ga4Var.e0(1024, 4);
        this.g = e0;
        br4 br4Var = new br4();
        String str = this.c;
        br4Var.r = ik7.n(str);
        br4Var.s = ik7.n(str);
        ttb.v(br4Var, e0);
        this.f.B();
        this.f.m0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
