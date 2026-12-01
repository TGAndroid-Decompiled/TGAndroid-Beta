package defpackage;

import java.math.RoundingMode;
public final class q1d implements r1d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final m94 a;
    public final x6c b;
    public final ys9 c;
    public final int d;
    public final byte[] e;
    public final j28 f;
    public final int g;
    public final jq4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public q1d(m94 m94Var, x6c x6cVar, ys9 ys9Var) {
        int i;
        this.a = m94Var;
        this.b = x6cVar;
        this.c = ys9Var;
        int i2 = ys9Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        j28 j28Var = new j28((byte[]) ys9Var.f);
        j28Var.t();
        int t = j28Var.t();
        this.d = t;
        int i3 = ys9Var.a;
        int i4 = ys9Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (ys9Var.d * i3)) + 1;
        if (t == i5) {
            int g = ghc.g(max, t);
            this.e = new byte[g * i4];
            this.f = new j28((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            iq4 iq4Var = new iq4();
            iq4Var.s = oj7.n("audio/raw");
            iq4Var.i = i6;
            iq4Var.j = i6;
            iq4Var.t = (max << 1) * i3;
            iq4Var.M = i3;
            int i7 = ys9Var.e;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            iq4Var.N = i;
            iq4Var.O = i2;
            iq4Var.P = 2;
            this.h = new jq4(iq4Var);
            return;
        }
        throw m28.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.ic3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q1d.a(ic3, long):boolean");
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
        v1d v1dVar = new v1d(this.c, this.d, i, j);
        this.a.f0(v1dVar);
        jq4 jq4Var = this.h;
        x6c x6cVar = this.b;
        x6cVar.g(jq4Var);
        x6cVar.d(v1dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        ys9 ys9Var = this.c;
        long j3 = ys9Var.b;
        String str = ghc.a;
        long b0 = j + ghc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * ys9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
