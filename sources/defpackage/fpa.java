package defpackage;

import java.util.List;
public final class fpa implements h94 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public j94 f;
    public y4c g;

    public fpa(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(i94 i94Var, v21 v21Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            okb.c();
            return 0;
        }
        y4c y4cVar = this.g;
        y4cVar.getClass();
        int f = y4cVar.f(i94Var, 1024, true);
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
    public final boolean c(i94 i94Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z);
        n08 n08Var = new n08(i);
        ((kc3) i94Var).d(n08Var.a, 0, i, false);
        if (n08Var.H() == i2) {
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
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.f = j94Var;
        y4c e0 = j94Var.e0(1024, 4);
        this.g = e0;
        mp4 mp4Var = new mp4();
        String str = this.c;
        mp4Var.r = hi7.n(str);
        mp4Var.s = hi7.n(str);
        yqb.v(mp4Var, e0);
        this.f.B();
        this.f.m0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
