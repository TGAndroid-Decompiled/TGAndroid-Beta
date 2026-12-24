package defpackage;

import java.util.List;
public final class ob implements za4 {
    public final int a;
    public final m88 d;
    public final jf1 e;
    public bb4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final pb b = new pb(0, null, "audio/mp4a-latm", true);
    public final m88 c = new m88(2048);
    public int i = -1;
    public long h = -1;

    public ob(int i) {
        this.a = i;
        m88 m88Var = new m88(10);
        this.d = m88Var;
        byte[] bArr = m88Var.a;
        this.e = new jf1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.ab4 r20, defpackage.b31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        sd3 sd3Var = (sd3) ab4Var;
        int g = g(sd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            m88 m88Var = this.d;
            sd3Var.d(m88Var.a, 0, 2, false);
            m88Var.N(0);
            if ((m88Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                sd3Var.d(m88Var.a, 0, 4, false);
                jf1 jf1Var = this.e;
                jf1Var.l(14);
                int f = jf1Var.f(13);
                if (f <= 6) {
                    i++;
                    sd3Var.f = 0;
                    sd3Var.a(i, false);
                } else {
                    sd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                sd3Var.f = 0;
                sd3Var.a(i, false);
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
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
        this.b.h(bb4Var, new ljc(0, 1));
        bb4Var.j0();
    }

    public final int g(sd3 sd3Var) {
        int i = 0;
        while (true) {
            m88 m88Var = this.d;
            sd3Var.d(m88Var.a, 0, 10, false);
            m88Var.N(0);
            if (m88Var.D() != 4801587) {
                break;
            }
            m88Var.O(3);
            int z = m88Var.z();
            i += z + 10;
            sd3Var.a(z, false);
        }
        sd3Var.f = 0;
        sd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
