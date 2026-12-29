package defpackage;

import java.math.RoundingMode;
public final class sxf implements rxf {
    public final zb4 a;
    public final e0f b;
    public final wn2 c;
    public final et4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public sxf(zb4 zb4Var, e0f e0fVar, wn2 wn2Var, String str, int i) {
        int i2;
        this.a = zb4Var;
        this.b = e0fVar;
        this.c = wn2Var;
        int i3 = wn2Var.a;
        int i4 = wn2Var.b;
        int i5 = (wn2Var.d * i3) / 8;
        int i6 = wn2Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            dt4 dt4Var = new dt4();
            dt4Var.r = xn7.n("audio/wav");
            dt4Var.s = xn7.n(str);
            dt4Var.i = i8;
            dt4Var.j = i8;
            dt4Var.t = max;
            dt4Var.M = i3;
            int i9 = wn2Var.f;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            dt4Var.N = i2;
            dt4Var.O = i4;
            dt4Var.P = i;
            this.d = new et4(dt4Var);
            return;
        }
        throw u88.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(td3 td3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(td3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        wn2 wn2Var = this.c;
        int i4 = wn2Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = wn2Var.b;
            String str = lbf.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + lbf.g0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        vxf vxfVar = new vxf(this.c, 1, i, j);
        this.a.h1(vxfVar);
        et4 et4Var = this.d;
        e0f e0fVar = this.b;
        e0fVar.g(et4Var);
        e0fVar.d(vxfVar.e);
    }
}
