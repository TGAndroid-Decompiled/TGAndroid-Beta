package defpackage;

import java.math.RoundingMode;
public final class f7d implements g7d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final eb4 a;
    public final fcc b;
    public final fx9 c;
    public final int d;
    public final byte[] e;
    public final t68 f;
    public final int g;
    public final is4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public f7d(eb4 eb4Var, fcc fccVar, fx9 fx9Var) {
        int i;
        this.a = eb4Var;
        this.b = fccVar;
        this.c = fx9Var;
        int i2 = fx9Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        t68 t68Var = new t68((byte[]) fx9Var.f);
        t68Var.t();
        int t = t68Var.t();
        this.d = t;
        int i3 = fx9Var.a;
        int i4 = fx9Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (fx9Var.d * i3)) + 1;
        if (t == i5) {
            int g = pmc.g(max, t);
            this.e = new byte[g * i4];
            this.f = new t68((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            hs4 hs4Var = new hs4();
            hs4Var.s = um7.n("audio/raw");
            hs4Var.i = i6;
            hs4Var.j = i6;
            hs4Var.t = (max << 1) * i3;
            hs4Var.M = i3;
            int i7 = fx9Var.e;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            hs4Var.N = i;
            hs4Var.O = i2;
            hs4Var.P = 2;
            this.h = new is4(hs4Var);
            return;
        }
        throw w68.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.yd3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7d.a(yd3, long):boolean");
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
        k7d k7dVar = new k7d(this.c, this.d, i, j);
        this.a.w0(k7dVar);
        is4 is4Var = this.h;
        fcc fccVar = this.b;
        fccVar.g(is4Var);
        fccVar.d(k7dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        fx9 fx9Var = this.c;
        long j3 = fx9Var.b;
        String str = pmc.a;
        long b0 = j + pmc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * fx9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
