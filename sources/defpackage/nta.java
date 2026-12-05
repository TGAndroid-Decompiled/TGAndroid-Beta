package defpackage;

import java.util.List;
public final class nta implements ea4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public ga4 f;
    public j9c g;

    public nta(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(fa4 fa4Var, u21 u21Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            xob.b();
            return 0;
        }
        j9c j9cVar = this.g;
        j9cVar.getClass();
        int f = j9cVar.f(fa4Var, 1024, true);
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
        q4f.p(z);
        l48 l48Var = new l48(i);
        ((bd3) fa4Var).d(l48Var.a, 0, i, false);
        if (l48Var.H() == i2) {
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
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
        j9c e0 = ga4Var.e0(1024, 4);
        this.g = e0;
        lr4 lr4Var = new lr4();
        String str = this.c;
        lr4Var.r = uk7.n(str);
        lr4Var.s = uk7.n(str);
        wub.w(lr4Var, e0);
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
