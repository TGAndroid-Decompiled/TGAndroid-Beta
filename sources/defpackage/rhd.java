package defpackage;

import java.math.RoundingMode;
public final class rhd implements qhd {
    public final re4 a;
    public final rkc b;
    public final qp2 c;
    public final ew4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public rhd(re4 re4Var, rkc rkcVar, qp2 qp2Var, String str, int i) {
        int i2;
        this.a = re4Var;
        this.b = rkcVar;
        this.c = qp2Var;
        int i3 = qp2Var.a;
        int i4 = qp2Var.b;
        int i5 = (qp2Var.d * i3) / 8;
        int i6 = qp2Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            dw4 dw4Var = new dw4();
            dw4Var.r = ns7.n("audio/wav");
            dw4Var.s = ns7.n(str);
            dw4Var.i = i8;
            dw4Var.j = i8;
            dw4Var.t = max;
            dw4Var.M = i3;
            int i9 = qp2Var.f;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            dw4Var.N = i2;
            dw4Var.O = i4;
            dw4Var.P = i;
            this.d = new ew4(dw4Var);
            return;
        }
        throw md8.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(tf3 tf3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(tf3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        qp2 qp2Var = this.c;
        int i4 = qp2Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = qp2Var.b;
            String str = ovc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + ovc.g0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
            this.h += i5;
            this.g = i7;
        }
        if (i <= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override
    public final void c(int i, long j) {
        uhd uhdVar = new uhd(this.c, 1, i, j);
        this.a.S1(uhdVar);
        ew4 ew4Var = this.d;
        rkc rkcVar = this.b;
        rkcVar.g(ew4Var);
        rkcVar.d(uhdVar.e);
    }
}
