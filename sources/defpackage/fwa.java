package defpackage;

import java.util.List;
public final class fwa implements cb4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public eb4 f;
    public hcc g;

    public fwa(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(db4 db4Var, e31 e31Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            vrb.a();
            return 0;
        }
        hcc hccVar = this.g;
        hccVar.getClass();
        int f = hccVar.f(db4Var, 1024, true);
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
    public final boolean c(db4 db4Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        o7f.p(z);
        v68 v68Var = new v68(i);
        ((yd3) db4Var).f(v68Var.a, 0, i, false);
        if (v68Var.H() == i2) {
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
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.f = eb4Var;
        hcc m0 = eb4Var.m0(1024, 4);
        this.g = m0;
        hs4 hs4Var = new hs4();
        String str = this.c;
        hs4Var.r = wm7.n(str);
        hs4Var.s = wm7.n(str);
        n4c.v(hs4Var, m0);
        this.f.C();
        this.f.w0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
