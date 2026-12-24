package defpackage;

import java.math.RoundingMode;
public final class qad implements pad {
    public final bb4 a;
    public final wec b;
    public final cz9 c;
    public final is4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public qad(bb4 bb4Var, wec wecVar, cz9 cz9Var, String str, int i) {
        int i2;
        this.a = bb4Var;
        this.b = wecVar;
        this.c = cz9Var;
        int i3 = cz9Var.a;
        int i4 = cz9Var.b;
        int i5 = (cz9Var.d * i3) / 8;
        int i6 = cz9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            hs4 hs4Var = new hs4();
            hs4Var.r = yn7.n("audio/wav");
            hs4Var.s = yn7.n(str);
            hs4Var.i = i8;
            hs4Var.j = i8;
            hs4Var.t = max;
            hs4Var.M = i3;
            int i9 = cz9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            hs4Var.N = i2;
            hs4Var.O = i4;
            hs4Var.P = i;
            this.d = new is4(hs4Var);
            return;
        }
        throw p88.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(sd3 sd3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(sd3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        cz9 cz9Var = this.c;
        int i4 = cz9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = cz9Var.b;
            String str = spc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + spc.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        tad tadVar = new tad(this.c, 1, i, j);
        this.a.u0(tadVar);
        is4 is4Var = this.d;
        wec wecVar = this.b;
        wecVar.g(is4Var);
        wecVar.d(tadVar.e);
    }
}
