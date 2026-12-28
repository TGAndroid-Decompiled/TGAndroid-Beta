package defpackage;

import java.math.RoundingMode;
public final class utf implements vtf {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final yb4 a;
    public final axe b;
    public final vn2 c;
    public final int d;
    public final byte[] e;
    public final z68 f;
    public final int g;
    public final dt4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public utf(yb4 yb4Var, axe axeVar, vn2 vn2Var) {
        int i;
        this.a = yb4Var;
        this.b = axeVar;
        this.c = vn2Var;
        int i2 = vn2Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        z68 z68Var = new z68((byte[]) vn2Var.e);
        z68Var.t();
        int t = z68Var.t();
        this.d = t;
        int i3 = vn2Var.a;
        int i4 = vn2Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (vn2Var.d * i3)) + 1;
        if (t == i5) {
            int g = t7f.g(max, t);
            this.e = new byte[g * i4];
            this.f = new z68((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            ct4 ct4Var = new ct4();
            ct4Var.s = sm7.n("audio/raw");
            ct4Var.i = i6;
            ct4Var.j = i6;
            ct4Var.t = (max << 1) * i3;
            ct4Var.M = i3;
            int i7 = vn2Var.f;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            ct4Var.N = i;
            ct4Var.O = i2;
            ct4Var.P = 2;
            this.h = new dt4(ct4Var);
            return;
        }
        throw c78.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.sd3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.utf.a(sd3, long):boolean");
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
        ztf ztfVar = new ztf(this.c, this.d, i, j);
        this.a.Z0(ztfVar);
        dt4 dt4Var = this.h;
        axe axeVar = this.b;
        axeVar.g(dt4Var);
        axeVar.d(ztfVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        vn2 vn2Var = this.c;
        long j3 = vn2Var.b;
        String str = t7f.a;
        long g0 = j + t7f.g0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * vn2Var.a;
        this.b.a(g0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
