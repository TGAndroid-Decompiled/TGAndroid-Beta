package defpackage;

import java.math.RoundingMode;
public final class r4d implements q4d {
    public final ka4 a;
    public final p9c b;
    public final iv9 c;
    public final or4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public r4d(ka4 ka4Var, p9c p9cVar, iv9 iv9Var, String str, int i) {
        int i2;
        this.a = ka4Var;
        this.b = p9cVar;
        this.c = iv9Var;
        int i3 = iv9Var.a;
        int i4 = iv9Var.b;
        int i5 = (iv9Var.d * i3) / 8;
        int i6 = iv9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            nr4 nr4Var = new nr4();
            nr4Var.r = al7.n("audio/wav");
            nr4Var.s = al7.n(str);
            nr4Var.i = i8;
            nr4Var.j = i8;
            nr4Var.t = max;
            nr4Var.M = i3;
            int i9 = iv9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            nr4Var.N = i2;
            nr4Var.O = i4;
            nr4Var.P = i;
            this.d = new or4(nr4Var);
            return;
        }
        throw u48.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(hd3 hd3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(hd3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        iv9 iv9Var = this.c;
        int i4 = iv9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = iv9Var.b;
            String str = dkc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + dkc.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        u4d u4dVar = new u4d(this.c, 1, i, j);
        this.a.l0(u4dVar);
        or4 or4Var = this.d;
        p9c p9cVar = this.b;
        p9cVar.g(or4Var);
        p9cVar.d(u4dVar.e);
    }
}
