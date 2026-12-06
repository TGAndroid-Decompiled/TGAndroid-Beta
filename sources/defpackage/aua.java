package defpackage;

import java.util.List;
public final class aua implements ia4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public ka4 f;
    public p9c g;

    public aua(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(ja4 ja4Var, z21 z21Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            fpb.b();
            return 0;
        }
        p9c p9cVar = this.g;
        p9cVar.getClass();
        int f = p9cVar.f(ja4Var, 1024, true);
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
    public final boolean c(ja4 ja4Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        r48 r48Var = new r48(i);
        ((hd3) ja4Var).d(r48Var.a, 0, i, false);
        if (r48Var.H() == i2) {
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
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.f = ka4Var;
        p9c a0 = ka4Var.a0(1024, 4);
        this.g = a0;
        nr4 nr4Var = new nr4();
        String str = this.c;
        nr4Var.r = al7.n(str);
        nr4Var.s = al7.n(str);
        pvb.v(nr4Var, a0);
        this.f.B();
        this.f.l0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
