package defpackage;

import java.util.List;
public final class cwa implements bb4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public db4 f;
    public dcc g;

    public cwa(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(cb4 cb4Var, e31 e31Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            prb.a();
            return 0;
        }
        dcc dccVar = this.g;
        dccVar.getClass();
        int f = dccVar.f(cb4Var, 1024, true);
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
    public final boolean c(cb4 cb4Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        k7f.p(z);
        s68 s68Var = new s68(i);
        ((yd3) cb4Var).f(s68Var.a, 0, i, false);
        if (s68Var.H() == i2) {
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
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        this.f = db4Var;
        dcc m0 = db4Var.m0(1024, 4);
        this.g = m0;
        gs4 gs4Var = new gs4();
        String str = this.c;
        gs4Var.r = tm7.n(str);
        gs4Var.s = tm7.n(str);
        j4c.v(gs4Var, m0);
        this.f.C();
        this.f.w0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final bb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
