package defpackage;

import java.util.List;
public final class f4 implements l94 {
    public final g4 a = new g4("audio/ac3");
    public final m28 b = new m28(2786);
    public boolean c;

    @Override
    public final int b(m94 m94Var, h21 h21Var) {
        m28 m28Var = this.b;
        int read = ((ic3) m94Var).read(m28Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        m28Var.N(0);
        m28Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(m28Var);
        return 0;
    }

    @Override
    public final boolean c(m94 m94Var) {
        ic3 ic3Var;
        int a;
        m28 m28Var = new m28(10);
        int i = 0;
        while (true) {
            ic3Var = (ic3) m94Var;
            ic3Var.d(m28Var.a, 0, 10, false);
            m28Var.N(0);
            if (m28Var.D() != 4801587) {
                break;
            }
            m28Var.O(3);
            int z = m28Var.z();
            i += z + 10;
            ic3Var.a(z, false);
        }
        ic3Var.f = 0;
        ic3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            ic3Var.d(m28Var.a, 0, 6, false);
            m28Var.N(0);
            if (m28Var.H() != 2935) {
                ic3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                ic3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = m28Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = bf3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                ic3Var.a(a - 6, false);
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.a.h(n94Var, new nbc(0, 1));
        n94Var.B();
        n94Var.f0(new ad0(-9223372036854775807L));
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
