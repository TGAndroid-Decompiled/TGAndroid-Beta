package defpackage;

import java.math.RoundingMode;
public final class f7d implements e7d {
    public final db4 a;
    public final dcc b;
    public final ex9 c;
    public final hs4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public f7d(db4 db4Var, dcc dccVar, ex9 ex9Var, String str, int i) {
        int i2;
        this.a = db4Var;
        this.b = dccVar;
        this.c = ex9Var;
        int i3 = ex9Var.a;
        int i4 = ex9Var.b;
        int i5 = (ex9Var.d * i3) / 8;
        int i6 = ex9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            gs4 gs4Var = new gs4();
            gs4Var.r = tm7.n("audio/wav");
            gs4Var.s = tm7.n(str);
            gs4Var.i = i8;
            gs4Var.j = i8;
            gs4Var.t = max;
            gs4Var.M = i3;
            int i9 = ex9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            gs4Var.N = i2;
            gs4Var.O = i4;
            gs4Var.P = i;
            this.d = new hs4(gs4Var);
            return;
        }
        throw v68.a("Expected block size: " + i5 + "; got: " + i6, null);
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
        ex9 ex9Var = this.c;
        int i4 = ex9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = ex9Var.b;
            String str = nmc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + nmc.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        i7d i7dVar = new i7d(this.c, 1, i, j);
        this.a.w0(i7dVar);
        hs4 hs4Var = this.d;
        dcc dccVar = this.b;
        dccVar.g(hs4Var);
        dccVar.d(i7dVar.e);
    }
}
