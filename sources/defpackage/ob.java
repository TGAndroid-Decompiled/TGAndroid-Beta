package defpackage;

import java.util.List;
public final class ob implements pe4 {
    public final int a;
    public final pb b;
    public final jd8 c;
    public final jd8 d;
    public final eg1 e;
    public re4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new jd8(2048);
        this.i = -1;
        this.h = -1L;
        jd8 jd8Var = new jd8(10);
        this.d = jd8Var;
        byte[] bArr = jd8Var.a;
        this.e = new eg1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.qe4 r20, defpackage.w31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        tf3 tf3Var = (tf3) qe4Var;
        int g = g(tf3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            jd8 jd8Var = this.d;
            tf3Var.l(jd8Var.a, 0, 2, false);
            jd8Var.N(0);
            if ((jd8Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                tf3Var.l(jd8Var.a, 0, 4, false);
                eg1 eg1Var = this.e;
                eg1Var.l(14);
                int f = eg1Var.f(13);
                if (f <= 6) {
                    i++;
                    tf3Var.f = 0;
                    tf3Var.a(i, false);
                } else {
                    tf3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                tf3Var.f = 0;
                tf3Var.a(i, false);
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
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.f = re4Var;
        this.b.h(re4Var, new mpc(0, 1));
        re4Var.E0();
    }

    public final int g(tf3 tf3Var) {
        int i = 0;
        while (true) {
            jd8 jd8Var = this.d;
            tf3Var.l(jd8Var.a, 0, 10, false);
            jd8Var.N(0);
            if (jd8Var.D() != 4801587) {
                break;
            }
            jd8Var.O(3);
            int z = jd8Var.z();
            i += z + 10;
            tf3Var.a(z, false);
        }
        tf3Var.f = 0;
        tf3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
