package defpackage;

import java.math.RoundingMode;
public final class k5d implements l5d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final oa4 a;
    public final jac b;
    public final ew9 c;
    public final int d;
    public final byte[] e;
    public final z58 f;
    public final int g;
    public final ur4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public k5d(oa4 oa4Var, jac jacVar, ew9 ew9Var) {
        int i;
        this.a = oa4Var;
        this.b = jacVar;
        this.c = ew9Var;
        int i2 = ew9Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        z58 z58Var = new z58((byte[]) ew9Var.f);
        z58Var.t();
        int t = z58Var.t();
        this.d = t;
        int i3 = ew9Var.a;
        int i4 = ew9Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (ew9Var.d * i3)) + 1;
        if (t == i5) {
            int g = wkc.g(max, t);
            this.e = new byte[g * i4];
            this.f = new z58((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            tr4 tr4Var = new tr4();
            tr4Var.s = gm7.n("audio/raw");
            tr4Var.i = i6;
            tr4Var.j = i6;
            tr4Var.t = (max << 1) * i3;
            tr4Var.M = i3;
            int i7 = ew9Var.e;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            tr4Var.N = i;
            tr4Var.O = i2;
            tr4Var.P = 2;
            this.h = new ur4(tr4Var);
            return;
        }
        throw c68.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.md3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k5d.a(md3, long):boolean");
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
        p5d p5dVar = new p5d(this.c, this.d, i, j);
        this.a.x0(p5dVar);
        ur4 ur4Var = this.h;
        jac jacVar = this.b;
        jacVar.g(ur4Var);
        jacVar.d(p5dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        ew9 ew9Var = this.c;
        long j3 = ew9Var.b;
        String str = wkc.a;
        long b0 = j + wkc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * ew9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
