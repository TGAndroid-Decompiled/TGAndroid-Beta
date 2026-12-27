package defpackage;

import java.math.RoundingMode;
public final class k3f implements l3f {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final of4 a;
    public final z5e b;
    public final kq2 c;
    public final int d;
    public final byte[] e;
    public final te8 f;
    public final int g;
    public final cx4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public k3f(of4 of4Var, z5e z5eVar, kq2 kq2Var) {
        int i;
        this.a = of4Var;
        this.b = z5eVar;
        this.c = kq2Var;
        int i2 = kq2Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        te8 te8Var = new te8((byte[]) kq2Var.e);
        te8Var.t();
        int t = te8Var.t();
        this.d = t;
        int i3 = kq2Var.a;
        int i4 = kq2Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (kq2Var.d * i3)) + 1;
        if (t == i5) {
            int g = ghe.g(max, t);
            this.e = new byte[g * i4];
            this.f = new te8((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            bx4 bx4Var = new bx4();
            bx4Var.s = vt7.n("audio/raw");
            bx4Var.i = i6;
            bx4Var.j = i6;
            bx4Var.t = (max << 1) * i3;
            bx4Var.M = i3;
            int i7 = kq2Var.f;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            bx4Var.N = i;
            bx4Var.O = i2;
            bx4Var.P = 2;
            this.h = new cx4(bx4Var);
            return;
        }
        throw we8.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.pg3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3f.a(pg3, long):boolean");
    }

    @Override
    public final void b(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    @Override
    public final void c(int i, long j) {
        p3f p3fVar = new p3f(this.c, this.d, i, j);
        this.a.F0(p3fVar);
        cx4 cx4Var = this.h;
        z5e z5eVar = this.b;
        z5eVar.g(cx4Var);
        z5eVar.d(p3fVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        kq2 kq2Var = this.c;
        long j3 = kq2Var.b;
        String str = ghe.a;
        long g0 = j + ghe.g0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * kq2Var.a;
        this.b.a(g0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
