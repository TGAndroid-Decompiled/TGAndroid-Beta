package defpackage;

import java.math.RoundingMode;
public final class qxf implements rxf {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final zb4 a;
    public final e0f b;
    public final wn2 c;
    public final int d;
    public final byte[] e;
    public final r88 f;
    public final int g;
    public final et4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public qxf(zb4 zb4Var, e0f e0fVar, wn2 wn2Var) {
        int i;
        this.a = zb4Var;
        this.b = e0fVar;
        this.c = wn2Var;
        int i2 = wn2Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        r88 r88Var = new r88((byte[]) wn2Var.e);
        r88Var.t();
        int t = r88Var.t();
        this.d = t;
        int i3 = wn2Var.a;
        int i4 = wn2Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (wn2Var.d * i3)) + 1;
        if (t == i5) {
            int g = lbf.g(max, t);
            this.e = new byte[g * i4];
            this.f = new r88((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            dt4 dt4Var = new dt4();
            dt4Var.s = xn7.n("audio/raw");
            dt4Var.i = i6;
            dt4Var.j = i6;
            dt4Var.t = (max << 1) * i3;
            dt4Var.M = i3;
            int i7 = wn2Var.f;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            dt4Var.N = i;
            dt4Var.O = i2;
            dt4Var.P = 2;
            this.h = new et4(dt4Var);
            return;
        }
        throw u88.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.td3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qxf.a(td3, long):boolean");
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
        vxf vxfVar = new vxf(this.c, this.d, i, j);
        this.a.h1(vxfVar);
        et4 et4Var = this.h;
        e0f e0fVar = this.b;
        e0fVar.g(et4Var);
        e0fVar.d(vxfVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        wn2 wn2Var = this.c;
        long j3 = wn2Var.b;
        String str = lbf.a;
        long g0 = j + lbf.g0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * wn2Var.a;
        this.b.a(g0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
