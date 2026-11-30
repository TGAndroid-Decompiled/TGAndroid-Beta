package defpackage;

import java.util.List;
public final class lb implements p84 {
    public final int a;
    public final i18 d;
    public final ae1 e;
    public r84 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final mb b = new mb(0, null, "audio/mp4a-latm", true);
    public final i18 c = new i18(2048);
    public int i = -1;
    public long h = -1;

    public lb(int i) {
        this.a = i;
        i18 i18Var = new i18(10);
        this.d = i18Var;
        byte[] bArr = i18Var.a;
        this.e = new ae1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.q84 r20, defpackage.w11 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
        ob3 ob3Var = (ob3) q84Var;
        int g = g(ob3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            i18 i18Var = this.d;
            ob3Var.d(i18Var.a, 0, 2, false);
            i18Var.N(0);
            if ((i18Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                ob3Var.d(i18Var.a, 0, 4, false);
                ae1 ae1Var = this.e;
                ae1Var.l(14);
                int f = ae1Var.f(13);
                if (f <= 6) {
                    i++;
                    ob3Var.f = 0;
                    ob3Var.a(i, false);
                } else {
                    ob3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                ob3Var.f = 0;
                ob3Var.a(i, false);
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
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.f = r84Var;
        this.b.h(r84Var, new iac(0, 1));
        r84Var.C();
    }

    public final int g(ob3 ob3Var) {
        int i = 0;
        while (true) {
            i18 i18Var = this.d;
            ob3Var.d(i18Var.a, 0, 10, false);
            i18Var.N(0);
            if (i18Var.D() != 4801587) {
                break;
            }
            i18Var.O(3);
            int z = i18Var.z();
            i += z + 10;
            ob3Var.a(z, false);
        }
        ob3Var.f = 0;
        ob3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
