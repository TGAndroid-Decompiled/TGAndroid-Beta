package defpackage;

import java.util.List;
public final class ob implements ma4 {
    public final int a;
    public final z58 d;
    public final kf1 e;
    public oa4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final pb b = new pb(0, null, "audio/mp4a-latm", true);
    public final z58 c = new z58(2048);
    public int i = -1;
    public long h = -1;

    public ob(int i) {
        this.a = i;
        z58 z58Var = new z58(10);
        this.d = z58Var;
        byte[] bArr = z58Var.a;
        this.e = new kf1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.na4 r20, defpackage.e31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
        md3 md3Var = (md3) na4Var;
        int g = g(md3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            z58 z58Var = this.d;
            md3Var.d(z58Var.a, 0, 2, false);
            z58Var.N(0);
            if ((z58Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                md3Var.d(z58Var.a, 0, 4, false);
                kf1 kf1Var = this.e;
                kf1Var.l(14);
                int f = kf1Var.f(13);
                if (f <= 6) {
                    i++;
                    md3Var.f = 0;
                    md3Var.a(i, false);
                } else {
                    md3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                md3Var.f = 0;
                md3Var.a(i, false);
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
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.f = oa4Var;
        this.b.h(oa4Var, new yec(0, 1));
        oa4Var.A();
    }

    public final int g(md3 md3Var) {
        int i = 0;
        while (true) {
            z58 z58Var = this.d;
            md3Var.d(z58Var.a, 0, 10, false);
            z58Var.N(0);
            if (z58Var.D() != 4801587) {
                break;
            }
            z58Var.O(3);
            int z = z58Var.z();
            i += z + 10;
            md3Var.a(z, false);
        }
        md3Var.f = 0;
        md3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
