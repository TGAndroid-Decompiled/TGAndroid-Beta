package defpackage;

import java.math.RoundingMode;
public final class k4d implements j4d {
    public final ga4 a;
    public final j9c b;
    public final xu9 c;
    public final mr4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public k4d(ga4 ga4Var, j9c j9cVar, xu9 xu9Var, String str, int i) {
        int i2;
        this.a = ga4Var;
        this.b = j9cVar;
        this.c = xu9Var;
        int i3 = xu9Var.a;
        int i4 = xu9Var.b;
        int i5 = (xu9Var.d * i3) / 8;
        int i6 = xu9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            lr4 lr4Var = new lr4();
            lr4Var.r = uk7.n("audio/wav");
            lr4Var.s = uk7.n(str);
            lr4Var.i = i8;
            lr4Var.j = i8;
            lr4Var.t = max;
            lr4Var.M = i3;
            int i9 = xu9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            lr4Var.N = i2;
            lr4Var.O = i4;
            lr4Var.P = i;
            this.d = new mr4(lr4Var);
            return;
        }
        throw o48.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(bd3 bd3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(bd3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        xu9 xu9Var = this.c;
        int i4 = xu9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = xu9Var.b;
            String str = wjc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + wjc.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        n4d n4dVar = new n4d(this.c, 1, i, j);
        this.a.m0(n4dVar);
        mr4 mr4Var = this.d;
        j9c j9cVar = this.b;
        j9cVar.g(mr4Var);
        j9cVar.d(n4dVar.e);
    }
}
