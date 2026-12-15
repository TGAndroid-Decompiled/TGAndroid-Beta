package defpackage;

import java.math.RoundingMode;
public final class t6d implements u6d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final bb4 a;
    public final wbc b;
    public final bx9 c;
    public final int d;
    public final byte[] e;
    public final p68 f;
    public final int g;
    public final fs4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public t6d(bb4 bb4Var, wbc wbcVar, bx9 bx9Var) {
        int i;
        this.a = bb4Var;
        this.b = wbcVar;
        this.c = bx9Var;
        int i2 = bx9Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        p68 p68Var = new p68((byte[]) bx9Var.f);
        p68Var.t();
        int t = p68Var.t();
        this.d = t;
        int i3 = bx9Var.a;
        int i4 = bx9Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (bx9Var.d * i3)) + 1;
        if (t == i5) {
            int g = gmc.g(max, t);
            this.e = new byte[g * i4];
            this.f = new p68((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            es4 es4Var = new es4();
            es4Var.s = qm7.n("audio/raw");
            es4Var.i = i6;
            es4Var.j = i6;
            es4Var.t = (max << 1) * i3;
            es4Var.M = i3;
            int i7 = bx9Var.e;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            es4Var.N = i;
            es4Var.O = i2;
            es4Var.P = 2;
            this.h = new fs4(es4Var);
            return;
        }
        throw s68.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.yd3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t6d.a(yd3, long):boolean");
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
        y6d y6dVar = new y6d(this.c, this.d, i, j);
        this.a.w0(y6dVar);
        fs4 fs4Var = this.h;
        wbc wbcVar = this.b;
        wbcVar.g(fs4Var);
        wbcVar.d(y6dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        bx9 bx9Var = this.c;
        long j3 = bx9Var.b;
        String str = gmc.a;
        long b0 = j + gmc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * bx9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
