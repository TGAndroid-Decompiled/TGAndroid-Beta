package defpackage;

import java.util.List;
public final class kra implements l94 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public n94 f;
    public a7c g;

    public kra(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(m94 m94Var, h21 h21Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            qmb.c();
            return 0;
        }
        a7c a7cVar = this.g;
        a7cVar.getClass();
        int f = a7cVar.f(m94Var, 1024, true);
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
    public final boolean c(m94 m94Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        x1f.p(z);
        m28 m28Var = new m28(i);
        ((ic3) m94Var).d(m28Var.a, 0, i, false);
        if (m28Var.H() == i2) {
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
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.f = n94Var;
        a7c c0 = n94Var.c0(1024, 4);
        this.g = c0;
        jq4 jq4Var = new jq4();
        String str = this.c;
        jq4Var.r = pj7.n(str);
        jq4Var.s = pj7.n(str);
        nsb.w(jq4Var, c0);
        this.f.B();
        this.f.f0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
