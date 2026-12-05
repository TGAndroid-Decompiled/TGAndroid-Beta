package defpackage;

import java.math.RoundingMode;
public final class i4d implements j4d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final ga4 a;
    public final j9c b;
    public final xu9 c;
    public final int d;
    public final byte[] e;
    public final l48 f;
    public final int g;
    public final mr4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public i4d(ga4 ga4Var, j9c j9cVar, xu9 xu9Var) {
        int i;
        this.a = ga4Var;
        this.b = j9cVar;
        this.c = xu9Var;
        int i2 = xu9Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        l48 l48Var = new l48((byte[]) xu9Var.f);
        l48Var.t();
        int t = l48Var.t();
        this.d = t;
        int i3 = xu9Var.a;
        int i4 = xu9Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (xu9Var.d * i3)) + 1;
        if (t == i5) {
            int g = wjc.g(max, t);
            this.e = new byte[g * i4];
            this.f = new l48((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            lr4 lr4Var = new lr4();
            lr4Var.s = uk7.n("audio/raw");
            lr4Var.i = i6;
            lr4Var.j = i6;
            lr4Var.t = (max << 1) * i3;
            lr4Var.M = i3;
            int i7 = xu9Var.e;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            lr4Var.N = i;
            lr4Var.O = i2;
            lr4Var.P = 2;
            this.h = new mr4(lr4Var);
            return;
        }
        throw o48.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.bd3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i4d.a(bd3, long):boolean");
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
        n4d n4dVar = new n4d(this.c, this.d, i, j);
        this.a.m0(n4dVar);
        mr4 mr4Var = this.h;
        j9c j9cVar = this.b;
        j9cVar.g(mr4Var);
        j9cVar.d(n4dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        xu9 xu9Var = this.c;
        long j3 = xu9Var.b;
        String str = wjc.a;
        long b0 = j + wjc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * xu9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
