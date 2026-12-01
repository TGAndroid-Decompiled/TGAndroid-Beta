package defpackage;

import java.math.RoundingMode;
public final class v1d implements u1d {
    public final n94 a;
    public final a7c b;
    public final bt9 c;
    public final kq4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public v1d(n94 n94Var, a7c a7cVar, bt9 bt9Var, String str, int i) {
        int i2;
        this.a = n94Var;
        this.b = a7cVar;
        this.c = bt9Var;
        int i3 = bt9Var.a;
        int i4 = bt9Var.b;
        int i5 = (bt9Var.d * i3) / 8;
        int i6 = bt9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            jq4 jq4Var = new jq4();
            jq4Var.r = pj7.n("audio/wav");
            jq4Var.s = pj7.n(str);
            jq4Var.i = i8;
            jq4Var.j = i8;
            jq4Var.t = max;
            jq4Var.M = i3;
            int i9 = bt9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            jq4Var.N = i2;
            jq4Var.O = i4;
            jq4Var.P = i;
            this.d = new kq4(jq4Var);
            return;
        }
        throw p28.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(ic3 ic3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(ic3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        bt9 bt9Var = this.c;
        int i4 = bt9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = bt9Var.b;
            String str = jhc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + jhc.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        y1d y1dVar = new y1d(this.c, 1, i, j);
        this.a.f0(y1dVar);
        kq4 kq4Var = this.d;
        a7c a7cVar = this.b;
        a7cVar.g(kq4Var);
        a7cVar.d(y1dVar.e);
    }
}
