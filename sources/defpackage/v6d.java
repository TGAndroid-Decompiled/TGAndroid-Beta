package defpackage;

import java.math.RoundingMode;
public final class v6d implements u6d {
    public final bb4 a;
    public final wbc b;
    public final bx9 c;
    public final fs4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public v6d(bb4 bb4Var, wbc wbcVar, bx9 bx9Var, String str, int i) {
        int i2;
        this.a = bb4Var;
        this.b = wbcVar;
        this.c = bx9Var;
        int i3 = bx9Var.a;
        int i4 = bx9Var.b;
        int i5 = (bx9Var.d * i3) / 8;
        int i6 = bx9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            es4 es4Var = new es4();
            es4Var.r = qm7.n("audio/wav");
            es4Var.s = qm7.n(str);
            es4Var.i = i8;
            es4Var.j = i8;
            es4Var.t = max;
            es4Var.M = i3;
            int i9 = bx9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            es4Var.N = i2;
            es4Var.O = i4;
            es4Var.P = i;
            this.d = new fs4(es4Var);
            return;
        }
        throw s68.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(yd3 yd3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(yd3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        bx9 bx9Var = this.c;
        int i4 = bx9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = bx9Var.b;
            String str = gmc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + gmc.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        y6d y6dVar = new y6d(this.c, 1, i, j);
        this.a.w0(y6dVar);
        fs4 fs4Var = this.d;
        wbc wbcVar = this.b;
        wbcVar.g(fs4Var);
        wbcVar.d(y6dVar.e);
    }
}
