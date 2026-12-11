package defpackage;

import java.util.List;
public final class nb implements la4 {
    public final int a;
    public final o58 d;
    public final jf1 e;
    public na4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final ob b = new ob(0, null, "audio/mp4a-latm", true);
    public final o58 c = new o58(2048);
    public int i = -1;
    public long h = -1;

    public nb(int i) {
        this.a = i;
        o58 o58Var = new o58(10);
        this.d = o58Var;
        byte[] bArr = o58Var.a;
        this.e = new jf1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.ma4 r20, defpackage.e31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb.b(ma4, e31):int");
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        kd3 kd3Var = (kd3) ma4Var;
        int g = g(kd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            o58 o58Var = this.d;
            kd3Var.d(o58Var.a, 0, 2, false);
            o58Var.N(0);
            if ((o58Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                kd3Var.d(o58Var.a, 0, 4, false);
                jf1 jf1Var = this.e;
                jf1Var.l(14);
                int f = jf1Var.f(13);
                if (f <= 6) {
                    i++;
                    kd3Var.f = 0;
                    kd3Var.a(i, false);
                } else {
                    kd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                kd3Var.f = 0;
                kd3Var.a(i, false);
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
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.f = na4Var;
        this.b.h(na4Var, new tec(0, 1));
        na4Var.B();
    }

    public final int g(kd3 kd3Var) {
        int i = 0;
        while (true) {
            o58 o58Var = this.d;
            kd3Var.d(o58Var.a, 0, 10, false);
            o58Var.N(0);
            if (o58Var.D() != 4801587) {
                break;
            }
            o58Var.O(3);
            int z = o58Var.z();
            i += z + 10;
            kd3Var.a(z, false);
        }
        kd3Var.f = 0;
        kd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
