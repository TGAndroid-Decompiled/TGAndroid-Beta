package defpackage;

import java.math.RoundingMode;
public final class m5d implements l5d {
    public final oa4 a;
    public final jac b;
    public final ew9 c;
    public final ur4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public m5d(oa4 oa4Var, jac jacVar, ew9 ew9Var, String str, int i) {
        int i2;
        this.a = oa4Var;
        this.b = jacVar;
        this.c = ew9Var;
        int i3 = ew9Var.a;
        int i4 = ew9Var.b;
        int i5 = (ew9Var.d * i3) / 8;
        int i6 = ew9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            tr4 tr4Var = new tr4();
            tr4Var.r = gm7.n("audio/wav");
            tr4Var.s = gm7.n(str);
            tr4Var.i = i8;
            tr4Var.j = i8;
            tr4Var.t = max;
            tr4Var.M = i3;
            int i9 = ew9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            tr4Var.N = i2;
            tr4Var.O = i4;
            tr4Var.P = i;
            this.d = new ur4(tr4Var);
            return;
        }
        throw c68.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(md3 md3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(md3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        ew9 ew9Var = this.c;
        int i4 = ew9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = ew9Var.b;
            String str = wkc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + wkc.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        p5d p5dVar = new p5d(this.c, 1, i, j);
        this.a.x0(p5dVar);
        ur4 ur4Var = this.d;
        jac jacVar = this.b;
        jacVar.g(ur4Var);
        jacVar.d(p5dVar.e);
    }
}
