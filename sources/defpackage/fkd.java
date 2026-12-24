package defpackage;

import java.math.RoundingMode;
public final class fkd implements ekd {
    public final vf4 a;
    public final vmc b;
    public final sq2 c;
    public final ix4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public fkd(vf4 vf4Var, vmc vmcVar, sq2 sq2Var, String str, int i) {
        int i2;
        this.a = vf4Var;
        this.b = vmcVar;
        this.c = sq2Var;
        int i3 = sq2Var.a;
        int i4 = sq2Var.b;
        int i5 = (sq2Var.d * i3) / 8;
        int i6 = sq2Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            hx4 hx4Var = new hx4();
            hx4Var.r = zt7.n("audio/wav");
            hx4Var.s = zt7.n(str);
            hx4Var.i = i8;
            hx4Var.j = i8;
            hx4Var.t = max;
            hx4Var.M = i3;
            int i9 = sq2Var.f;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            hx4Var.N = i2;
            hx4Var.O = i4;
            hx4Var.P = i;
            this.d = new ix4(hx4Var);
            return;
        }
        throw bf8.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(xg3 xg3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(xg3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        sq2 sq2Var = this.c;
        int i4 = sq2Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = sq2Var.b;
            String str = ayc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + ayc.g0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        ikd ikdVar = new ikd(this.c, 1, i, j);
        this.a.A1(ikdVar);
        ix4 ix4Var = this.d;
        vmc vmcVar = this.b;
        vmcVar.g(ix4Var);
        vmcVar.d(ikdVar.e);
    }
}
