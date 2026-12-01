package defpackage;

import java.util.List;
public final class kb implements l94 {
    public final int a;
    public final m28 d;
    public final ne1 e;
    public n94 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final lb b = new lb(0, null, "audio/mp4a-latm", true);
    public final m28 c = new m28(2048);
    public int i = -1;
    public long h = -1;

    public kb(int i) {
        this.a = i;
        m28 m28Var = new m28(10);
        this.d = m28Var;
        byte[] bArr = m28Var.a;
        this.e = new ne1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.m94 r20, defpackage.h21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kb.b(m94, h21):int");
    }

    @Override
    public final boolean c(m94 m94Var) {
        ic3 ic3Var = (ic3) m94Var;
        int g = g(ic3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            m28 m28Var = this.d;
            ic3Var.d(m28Var.a, 0, 2, false);
            m28Var.N(0);
            if ((m28Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                ic3Var.d(m28Var.a, 0, 4, false);
                ne1 ne1Var = this.e;
                ne1Var.l(14);
                int f = ne1Var.f(13);
                if (f <= 6) {
                    i++;
                    ic3Var.f = 0;
                    ic3Var.a(i, false);
                } else {
                    ic3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                ic3Var.f = 0;
                ic3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.f = n94Var;
        this.b.h(n94Var, new nbc(0, 1));
        n94Var.B();
    }

    public final int g(ic3 ic3Var) {
        int i = 0;
        while (true) {
            m28 m28Var = this.d;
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
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
