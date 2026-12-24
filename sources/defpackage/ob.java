package defpackage;

import java.util.List;
public final class ob implements tf4 {
    public final int a;
    public final pb b;
    public final ye8 c;
    public final ye8 d;
    public final dh1 e;
    public vf4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new ye8(2048);
        this.i = -1;
        this.h = -1L;
        ye8 ye8Var = new ye8(10);
        this.d = ye8Var;
        byte[] bArr = ye8Var.a;
        this.e = new dh1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.uf4 r20, defpackage.w41 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        xg3 xg3Var = (xg3) uf4Var;
        int g = g(xg3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            ye8 ye8Var = this.d;
            xg3Var.h(ye8Var.a, 0, 2, false);
            ye8Var.N(0);
            if ((ye8Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                xg3Var.h(ye8Var.a, 0, 4, false);
                dh1 dh1Var = this.e;
                dh1Var.l(14);
                int f = dh1Var.f(13);
                if (f <= 6) {
                    i++;
                    xg3Var.f = 0;
                    xg3Var.a(i, false);
                } else {
                    xg3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                xg3Var.f = 0;
                xg3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.k = false;
        this.b.c();
        this.g = j2;
    }

    @Override
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.f = vf4Var;
        this.b.g(vf4Var, new rrc(0, 1));
        vf4Var.a0();
    }

    public final int g(xg3 xg3Var) {
        int i = 0;
        while (true) {
            ye8 ye8Var = this.d;
            xg3Var.h(ye8Var.a, 0, 10, false);
            ye8Var.N(0);
            if (ye8Var.D() != 4801587) {
                break;
            }
            ye8Var.O(3);
            int z = ye8Var.z();
            i += z + 10;
            xg3Var.a(z, false);
        }
        xg3Var.f = 0;
        xg3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
