package defpackage;

import java.util.List;
public final class lb implements h94 {
    public final int a;
    public final n08 d;
    public final ze1 e;
    public j94 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final mb b = new mb(0, null, "audio/mp4a-latm", true);
    public final n08 c = new n08(2048);
    public int i = -1;
    public long h = -1;

    public lb(int i) {
        this.a = i;
        n08 n08Var = new n08(10);
        this.d = n08Var;
        byte[] bArr = n08Var.a;
        this.e = new ze1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.i94 r20, defpackage.v21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
        kc3 kc3Var = (kc3) i94Var;
        int g = g(kc3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            n08 n08Var = this.d;
            kc3Var.d(n08Var.a, 0, 2, false);
            n08Var.N(0);
            if ((n08Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                kc3Var.d(n08Var.a, 0, 4, false);
                ze1 ze1Var = this.e;
                ze1Var.l(14);
                int f = ze1Var.f(13);
                if (f <= 6) {
                    i++;
                    kc3Var.f = 0;
                    kc3Var.a(i, false);
                } else {
                    kc3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                kc3Var.f = 0;
                kc3Var.a(i, false);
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
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.f = j94Var;
        this.b.h(j94Var, new m9c(0, 1));
        j94Var.B();
    }

    public final int g(kc3 kc3Var) {
        int i = 0;
        while (true) {
            n08 n08Var = this.d;
            kc3Var.d(n08Var.a, 0, 10, false);
            n08Var.N(0);
            if (n08Var.D() != 4801587) {
                break;
            }
            n08Var.O(3);
            int z = n08Var.z();
            i += z + 10;
            kc3Var.a(z, false);
        }
        kc3Var.f = 0;
        kc3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
