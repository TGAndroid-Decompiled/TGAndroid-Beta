package defpackage;

import java.util.List;
public final class mb implements xb4 {
    public final int a;
    public final nb b;
    public final r88 c;
    public final r88 d;
    public final pf1 e;
    public zb4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public mb(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new nb(0, null, "audio/mp4a-latm", true);
        this.c = new r88(2048);
        this.i = -1;
        this.h = -1L;
        r88 r88Var = new r88(10);
        this.d = r88Var;
        byte[] bArr = r88Var.a;
        this.e = new pf1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.yb4 r20, defpackage.p31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        td3 td3Var = (td3) yb4Var;
        int g = g(td3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            r88 r88Var = this.d;
            td3Var.i(r88Var.a, 0, 2, false);
            r88Var.N(0);
            if ((r88Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                td3Var.i(r88Var.a, 0, 4, false);
                pf1 pf1Var = this.e;
                pf1Var.l(14);
                int f = pf1Var.f(13);
                if (f <= 6) {
                    i++;
                    td3Var.f = 0;
                    td3Var.a(i, false);
                } else {
                    td3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                td3Var.f = 0;
                td3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.k = false;
        this.b.g();
        this.g = j2;
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.f = zb4Var;
        this.b.k(zb4Var, new g5f(0, 1));
        zb4Var.z0();
    }

    public final int g(td3 td3Var) {
        int i = 0;
        while (true) {
            r88 r88Var = this.d;
            td3Var.i(r88Var.a, 0, 10, false);
            r88Var.N(0);
            if (r88Var.D() != 4801587) {
                break;
            }
            r88Var.O(3);
            int z = r88Var.z();
            i += z + 10;
            td3Var.a(z, false);
        }
        td3Var.f = 0;
        td3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
