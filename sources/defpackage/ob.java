package defpackage;

import java.util.List;
public final class ob implements cb4 {
    public final int a;
    public final t68 d;
    public final nf1 e;
    public eb4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final pb b = new pb(0, null, "audio/mp4a-latm", true);
    public final t68 c = new t68(2048);
    public int i = -1;
    public long h = -1;

    public ob(int i) {
        this.a = i;
        t68 t68Var = new t68(10);
        this.d = t68Var;
        byte[] bArr = t68Var.a;
        this.e = new nf1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.db4 r20, defpackage.e31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        yd3 yd3Var = (yd3) db4Var;
        int g = g(yd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            t68 t68Var = this.d;
            yd3Var.f(t68Var.a, 0, 2, false);
            t68Var.N(0);
            if ((t68Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                yd3Var.f(t68Var.a, 0, 4, false);
                nf1 nf1Var = this.e;
                nf1Var.l(14);
                int f = nf1Var.f(13);
                if (f <= 6) {
                    i++;
                    yd3Var.f = 0;
                    yd3Var.a(i, false);
                } else {
                    yd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                yd3Var.f = 0;
                yd3Var.a(i, false);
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
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.f = eb4Var;
        this.b.h(eb4Var, new vgc(0, 1));
        eb4Var.C();
    }

    public final int g(yd3 yd3Var) {
        int i = 0;
        while (true) {
            t68 t68Var = this.d;
            yd3Var.f(t68Var.a, 0, 10, false);
            t68Var.N(0);
            if (t68Var.D() != 4801587) {
                break;
            }
            t68Var.O(3);
            int z = t68Var.z();
            i += z + 10;
            yd3Var.a(z, false);
        }
        yd3Var.f = 0;
        yd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
