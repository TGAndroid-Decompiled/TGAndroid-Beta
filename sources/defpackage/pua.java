package defpackage;

import java.util.List;
public final class pua implements wb4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public yb4 f;
    public axe g;

    public pua(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(xb4 xb4Var, o31 o31Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            vce.a();
            return 0;
        }
        axe axeVar = this.g;
        axeVar.getClass();
        int f = axeVar.f(xb4Var, 1024, true);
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
    public final boolean c(xb4 xb4Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        z68 z68Var = new z68(i);
        ((sd3) xb4Var).i(z68Var.a, 0, i, false);
        if (z68Var.H() == i2) {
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
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.f = yb4Var;
        axe X0 = yb4Var.X0(1024, 4);
        this.g = X0;
        ct4 ct4Var = new ct4();
        String str = this.c;
        ct4Var.r = sm7.n(str);
        ct4Var.s = sm7.n(str);
        emb.u(ct4Var, X0);
        this.f.n0();
        this.f.Z0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
