package defpackage;

import java.math.RoundingMode;
public final class uid implements vid {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final tf4 a;
    public final llc b;
    public final qq2 c;
    public final int d;
    public final byte[] e;
    public final yd8 f;
    public final int g;
    public final gx4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public uid(tf4 tf4Var, llc llcVar, qq2 qq2Var) {
        int i;
        this.a = tf4Var;
        this.b = llcVar;
        this.c = qq2Var;
        int i2 = qq2Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        yd8 yd8Var = new yd8((byte[]) qq2Var.e);
        yd8Var.t();
        int t = yd8Var.t();
        this.d = t;
        int i3 = qq2Var.a;
        int i4 = qq2Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (qq2Var.d * i3)) + 1;
        if (t == i5) {
            int g = swc.g(max, t);
            this.e = new byte[g * i4];
            this.f = new yd8((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            fx4 fx4Var = new fx4();
            fx4Var.s = lt7.n("audio/raw");
            fx4Var.i = i6;
            fx4Var.j = i6;
            fx4Var.t = (max << 1) * i3;
            fx4Var.M = i3;
            int i7 = qq2Var.f;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            fx4Var.N = i;
            fx4Var.O = i2;
            fx4Var.P = 2;
            this.h = new gx4(fx4Var);
            return;
        }
        throw be8.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.vg3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uid.a(vg3, long):boolean");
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
        zid zidVar = new zid(this.c, this.d, i, j);
        this.a.z1(zidVar);
        gx4 gx4Var = this.h;
        llc llcVar = this.b;
        llcVar.g(gx4Var);
        llcVar.d(zidVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        qq2 qq2Var = this.c;
        long j3 = qq2Var.b;
        String str = swc.a;
        long g0 = j + swc.g0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * qq2Var.a;
        this.b.a(g0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
