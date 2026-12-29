package defpackage;

import java.util.List;
public final class jwa implements xb4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public zb4 f;
    public e0f g;

    public jwa(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(yb4 yb4Var, p31 p31Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            rfe.a();
            return 0;
        }
        e0f e0fVar = this.g;
        e0fVar.getClass();
        int f = e0fVar.f(yb4Var, 1024, true);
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
    public final boolean c(yb4 yb4Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        r88 r88Var = new r88(i);
        ((td3) yb4Var).i(r88Var.a, 0, i, false);
        if (r88Var.H() == i2) {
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
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.f = zb4Var;
        e0f Z0 = zb4Var.Z0(1024, 4);
        this.g = Z0;
        dt4 dt4Var = new dt4();
        String str = this.c;
        dt4Var.r = xn7.n(str);
        dt4Var.s = xn7.n(str);
        mob.u(dt4Var, Z0);
        this.f.z0();
        this.f.h1(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
