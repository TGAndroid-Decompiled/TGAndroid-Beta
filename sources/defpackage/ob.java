package defpackage;

import java.util.List;
public final class ob implements w94 {
    public final int a;
    public final pb b;
    public final h48 c;
    public final h48 d;
    public final af1 e;
    public y94 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new h48(2048);
        this.i = -1;
        this.h = -1L;
        h48 h48Var = new h48(10);
        this.d = h48Var;
        byte[] bArr = h48Var.a;
        this.e = new af1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.x94 r20, defpackage.d31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        ec3 ec3Var = (ec3) x94Var;
        int g = g(ec3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            h48 h48Var = this.d;
            ec3Var.f(h48Var.a, 0, 2, false);
            h48Var.N(0);
            if ((h48Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                ec3Var.f(h48Var.a, 0, 4, false);
                af1 af1Var = this.e;
                af1Var.l(14);
                int f = af1Var.f(13);
                if (f <= 6) {
                    i++;
                    ec3Var.f = 0;
                    ec3Var.a(i, false);
                } else {
                    ec3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                ec3Var.f = 0;
                ec3Var.a(i, false);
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
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.f = y94Var;
        this.b.h(y94Var, new mdf(0, 1));
        y94Var.O0();
    }

    public final int g(ec3 ec3Var) {
        int i = 0;
        while (true) {
            h48 h48Var = this.d;
            ec3Var.f(h48Var.a, 0, 10, false);
            h48Var.N(0);
            if (h48Var.D() != 4801587) {
                break;
            }
            h48Var.O(3);
            int z = h48Var.z();
            i += z + 10;
            ec3Var.a(z, false);
        }
        ec3Var.f = 0;
        ec3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
