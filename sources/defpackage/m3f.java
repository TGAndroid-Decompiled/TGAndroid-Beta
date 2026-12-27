package defpackage;

import java.math.RoundingMode;
public final class m3f implements l3f {
    public final of4 a;
    public final z5e b;
    public final kq2 c;
    public final cx4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public m3f(of4 of4Var, z5e z5eVar, kq2 kq2Var, String str, int i) {
        int i2;
        this.a = of4Var;
        this.b = z5eVar;
        this.c = kq2Var;
        int i3 = kq2Var.a;
        int i4 = kq2Var.b;
        int i5 = (kq2Var.d * i3) / 8;
        int i6 = kq2Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            bx4 bx4Var = new bx4();
            bx4Var.r = vt7.n("audio/wav");
            bx4Var.s = vt7.n(str);
            bx4Var.i = i8;
            bx4Var.j = i8;
            bx4Var.t = max;
            bx4Var.M = i3;
            int i9 = kq2Var.f;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            bx4Var.N = i2;
            bx4Var.O = i4;
            bx4Var.P = i;
            this.d = new cx4(bx4Var);
            return;
        }
        throw we8.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(pg3 pg3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(pg3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        kq2 kq2Var = this.c;
        int i4 = kq2Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = kq2Var.b;
            String str = ghe.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + ghe.g0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        p3f p3fVar = new p3f(this.c, 1, i, j);
        this.a.F0(p3fVar);
        cx4 cx4Var = this.d;
        z5e z5eVar = this.b;
        z5eVar.g(cx4Var);
        z5eVar.d(p3fVar.e);
    }
}
