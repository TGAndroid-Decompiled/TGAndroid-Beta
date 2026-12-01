package defpackage;

import java.math.RoundingMode;
public final class s1d implements r1d {
    public final m94 a;
    public final x6c b;
    public final ys9 c;
    public final jq4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public s1d(m94 m94Var, x6c x6cVar, ys9 ys9Var, String str, int i) {
        int i2;
        this.a = m94Var;
        this.b = x6cVar;
        this.c = ys9Var;
        int i3 = ys9Var.a;
        int i4 = ys9Var.b;
        int i5 = (ys9Var.d * i3) / 8;
        int i6 = ys9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            iq4 iq4Var = new iq4();
            iq4Var.r = oj7.n("audio/wav");
            iq4Var.s = oj7.n(str);
            iq4Var.i = i8;
            iq4Var.j = i8;
            iq4Var.t = max;
            iq4Var.M = i3;
            int i9 = ys9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            iq4Var.N = i2;
            iq4Var.O = i4;
            iq4Var.P = i;
            this.d = new jq4(iq4Var);
            return;
        }
        throw m28.a("Expected block size: " + i5 + "; got: " + i6, null);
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
        ys9 ys9Var = this.c;
        int i4 = ys9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = ys9Var.b;
            String str = ghc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + ghc.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        v1d v1dVar = new v1d(this.c, 1, i, j);
        this.a.f0(v1dVar);
        jq4 jq4Var = this.d;
        x6c x6cVar = this.b;
        x6cVar.g(jq4Var);
        x6cVar.d(v1dVar.e);
    }
}
