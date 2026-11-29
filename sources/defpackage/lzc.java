package defpackage;

import java.math.RoundingMode;
public final class lzc implements kzc {
    public final j94 a;
    public final y4c b;
    public final ar9 c;
    public final np4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public lzc(j94 j94Var, y4c y4cVar, ar9 ar9Var, String str, int i) {
        int i2;
        this.a = j94Var;
        this.b = y4cVar;
        this.c = ar9Var;
        int i3 = ar9Var.a;
        int i4 = ar9Var.b;
        int i5 = (ar9Var.d * i3) / 8;
        int i6 = ar9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            mp4 mp4Var = new mp4();
            mp4Var.r = hi7.n("audio/wav");
            mp4Var.s = hi7.n(str);
            mp4Var.i = i8;
            mp4Var.j = i8;
            mp4Var.t = max;
            mp4Var.M = i3;
            int i9 = ar9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            mp4Var.N = i2;
            mp4Var.O = i4;
            mp4Var.P = i;
            this.d = new np4(mp4Var);
            return;
        }
        throw q08.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(kc3 kc3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(kc3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        ar9 ar9Var = this.c;
        int i4 = ar9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = ar9Var.b;
            String str = ifc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + ifc.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        ozc ozcVar = new ozc(this.c, 1, i, j);
        this.a.m0(ozcVar);
        np4 np4Var = this.d;
        y4c y4cVar = this.b;
        y4cVar.g(np4Var);
        y4cVar.d(ozcVar.e);
    }
}
