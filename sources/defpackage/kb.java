package defpackage;

import java.util.List;
public final class kb implements k94 {
    public final int a;
    public final n28 d;
    public final ne1 e;
    public m94 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final lb b = new lb(0, null, "audio/mp4a-latm", true);
    public final n28 c = new n28(2048);
    public int i = -1;
    public long h = -1;

    public kb(int i) {
        this.a = i;
        n28 n28Var = new n28(10);
        this.d = n28Var;
        byte[] bArr = n28Var.a;
        this.e = new ne1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.l94 r20, defpackage.h21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kb.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        ic3 ic3Var = (ic3) l94Var;
        int g = g(ic3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            n28 n28Var = this.d;
            ic3Var.d(n28Var.a, 0, 2, false);
            n28Var.N(0);
            if ((n28Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                ic3Var.d(n28Var.a, 0, 4, false);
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
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.f = m94Var;
        this.b.h(m94Var, new qbc(0, 1));
        m94Var.B();
    }

    public final int g(ic3 ic3Var) {
        int i = 0;
        while (true) {
            n28 n28Var = this.d;
            ic3Var.d(n28Var.a, 0, 10, false);
            n28Var.N(0);
            if (n28Var.D() != 4801587) {
                break;
            }
            n28Var.O(3);
            int z = n28Var.z();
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
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
