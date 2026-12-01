package defpackage;

import java.math.RoundingMode;
public final class t1d implements u1d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final n94 a;
    public final a7c b;
    public final bt9 c;
    public final int d;
    public final byte[] e;
    public final m28 f;
    public final int g;
    public final kq4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public t1d(n94 n94Var, a7c a7cVar, bt9 bt9Var) {
        int i;
        this.a = n94Var;
        this.b = a7cVar;
        this.c = bt9Var;
        int i2 = bt9Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        m28 m28Var = new m28((byte[]) bt9Var.f);
        m28Var.t();
        int t = m28Var.t();
        this.d = t;
        int i3 = bt9Var.a;
        int i4 = bt9Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (bt9Var.d * i3)) + 1;
        if (t == i5) {
            int g = jhc.g(max, t);
            this.e = new byte[g * i4];
            this.f = new m28((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            jq4 jq4Var = new jq4();
            jq4Var.s = pj7.n("audio/raw");
            jq4Var.i = i6;
            jq4Var.j = i6;
            jq4Var.t = (max << 1) * i3;
            jq4Var.M = i3;
            int i7 = bt9Var.e;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            jq4Var.N = i;
            jq4Var.O = i2;
            jq4Var.P = 2;
            this.h = new kq4(jq4Var);
            return;
        }
        throw p28.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.ic3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t1d.a(ic3, long):boolean");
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
        y1d y1dVar = new y1d(this.c, this.d, i, j);
        this.a.f0(y1dVar);
        kq4 kq4Var = this.h;
        a7c a7cVar = this.b;
        a7cVar.g(kq4Var);
        a7cVar.d(y1dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        bt9 bt9Var = this.c;
        long j3 = bt9Var.b;
        String str = jhc.a;
        long b0 = j + jhc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * bt9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
