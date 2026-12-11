package defpackage;

import java.math.RoundingMode;
public final class c5d implements b5d {
    public final na4 a;
    public final dac b;
    public final uv9 c;
    public final sr4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public c5d(na4 na4Var, dac dacVar, uv9 uv9Var, String str, int i) {
        int i2;
        this.a = na4Var;
        this.b = dacVar;
        this.c = uv9Var;
        int i3 = uv9Var.a;
        int i4 = uv9Var.b;
        int i5 = (uv9Var.d * i3) / 8;
        int i6 = uv9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            rr4 rr4Var = new rr4();
            rr4Var.r = tl7.n("audio/wav");
            rr4Var.s = tl7.n(str);
            rr4Var.i = i8;
            rr4Var.j = i8;
            rr4Var.t = max;
            rr4Var.M = i3;
            int i9 = uv9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            rr4Var.N = i2;
            rr4Var.O = i4;
            rr4Var.P = i;
            this.d = new sr4(rr4Var);
            return;
        }
        throw r58.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(kd3 kd3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(kd3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        uv9 uv9Var = this.c;
        int i4 = uv9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = uv9Var.b;
            String str = nkc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + nkc.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        f5d f5dVar = new f5d(this.c, 1, i, j);
        this.a.Q0(f5dVar);
        sr4 sr4Var = this.d;
        dac dacVar = this.b;
        dacVar.g(sr4Var);
        dacVar.d(f5dVar.e);
    }
}
