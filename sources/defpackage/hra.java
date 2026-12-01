package defpackage;

import java.util.List;
public final class hra implements k94 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public m94 f;
    public x6c g;

    public hra(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(l94 l94Var, h21 h21Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            nmb.c();
            return 0;
        }
        x6c x6cVar = this.g;
        x6cVar.getClass();
        int f = x6cVar.f(l94Var, 1024, true);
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
    public final boolean c(l94 l94Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        u1f.p(z);
        j28 j28Var = new j28(i);
        ((ic3) l94Var).d(j28Var.a, 0, i, false);
        if (j28Var.H() == i2) {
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
        mr5 mr5Var = or5.b;
        return zd9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.f = m94Var;
        x6c c0 = m94Var.c0(1024, 4);
        this.g = c0;
        iq4 iq4Var = new iq4();
        String str = this.c;
        iq4Var.r = oj7.n(str);
        iq4Var.s = oj7.n(str);
        ksb.w(iq4Var, c0);
        this.f.B();
        this.f.f0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
