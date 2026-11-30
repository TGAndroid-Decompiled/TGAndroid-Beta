package defpackage;

import java.math.RoundingMode;
public final class bzc implements azc {
    public final p84 a;
    public final o4c b;
    public final qq9 c;
    public final ip4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public bzc(p84 p84Var, o4c o4cVar, qq9 qq9Var, String str, int i) {
        int i2;
        this.a = p84Var;
        this.b = o4cVar;
        this.c = qq9Var;
        int i3 = qq9Var.a;
        int i4 = qq9Var.b;
        int i5 = (qq9Var.d * i3) / 8;
        int i6 = qq9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            hp4 hp4Var = new hp4();
            hp4Var.r = lh7.n("audio/wav");
            hp4Var.s = lh7.n(str);
            hp4Var.i = i8;
            hp4Var.j = i8;
            hp4Var.t = max;
            hp4Var.M = i3;
            int i9 = qq9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            hp4Var.N = i2;
            hp4Var.O = i4;
            hp4Var.P = i;
            this.d = new ip4(hp4Var);
            return;
        }
        throw e08.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(lb3 lb3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(lb3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        qq9 qq9Var = this.c;
        int i4 = qq9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = qq9Var.b;
            String str = xec.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + xec.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        ezc ezcVar = new ezc(this.c, 1, i, j);
        this.a.m0(ezcVar);
        ip4 ip4Var = this.d;
        o4c o4cVar = this.b;
        o4cVar.g(ip4Var);
        o4cVar.d(ezcVar.e);
    }
}
