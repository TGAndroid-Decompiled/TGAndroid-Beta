package defpackage;

import java.math.RoundingMode;
public final class p4d implements q4d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final ka4 a;
    public final p9c b;
    public final iv9 c;
    public final int d;
    public final byte[] e;
    public final r48 f;
    public final int g;
    public final or4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public p4d(ka4 ka4Var, p9c p9cVar, iv9 iv9Var) {
        int i;
        this.a = ka4Var;
        this.b = p9cVar;
        this.c = iv9Var;
        int i2 = iv9Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        r48 r48Var = new r48((byte[]) iv9Var.f);
        r48Var.t();
        int t = r48Var.t();
        this.d = t;
        int i3 = iv9Var.a;
        int i4 = iv9Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (iv9Var.d * i3)) + 1;
        if (t == i5) {
            int g = dkc.g(max, t);
            this.e = new byte[g * i4];
            this.f = new r48((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            nr4 nr4Var = new nr4();
            nr4Var.s = al7.n("audio/raw");
            nr4Var.i = i6;
            nr4Var.j = i6;
            nr4Var.t = (max << 1) * i3;
            nr4Var.M = i3;
            int i7 = iv9Var.e;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            nr4Var.N = i;
            nr4Var.O = i2;
            nr4Var.P = 2;
            this.h = new or4(nr4Var);
            return;
        }
        throw u48.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.hd3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p4d.a(hd3, long):boolean");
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
        u4d u4dVar = new u4d(this.c, this.d, i, j);
        this.a.l0(u4dVar);
        or4 or4Var = this.h;
        p9c p9cVar = this.b;
        p9cVar.g(or4Var);
        p9cVar.d(u4dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        iv9 iv9Var = this.c;
        long j3 = iv9Var.b;
        String str = dkc.a;
        long b0 = j + dkc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * iv9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
