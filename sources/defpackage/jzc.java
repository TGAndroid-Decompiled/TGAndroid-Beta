package defpackage;

import java.math.RoundingMode;
public final class jzc implements kzc {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final j94 a;
    public final y4c b;
    public final ar9 c;
    public final int d;
    public final byte[] e;
    public final n08 f;
    public final int g;
    public final np4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public jzc(j94 j94Var, y4c y4cVar, ar9 ar9Var) {
        int i;
        this.a = j94Var;
        this.b = y4cVar;
        this.c = ar9Var;
        int i2 = ar9Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        n08 n08Var = new n08((byte[]) ar9Var.f);
        n08Var.t();
        int t = n08Var.t();
        this.d = t;
        int i3 = ar9Var.a;
        int i4 = ar9Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (ar9Var.d * i3)) + 1;
        if (t == i5) {
            int g = ifc.g(max, t);
            this.e = new byte[g * i4];
            this.f = new n08((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            mp4 mp4Var = new mp4();
            mp4Var.s = hi7.n("audio/raw");
            mp4Var.i = i6;
            mp4Var.j = i6;
            mp4Var.t = (max << 1) * i3;
            mp4Var.M = i3;
            int i7 = ar9Var.e;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            mp4Var.N = i;
            mp4Var.O = i2;
            mp4Var.P = 2;
            this.h = new np4(mp4Var);
            return;
        }
        throw q08.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.kc3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jzc.a(kc3, long):boolean");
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
        ozc ozcVar = new ozc(this.c, this.d, i, j);
        this.a.m0(ozcVar);
        np4 np4Var = this.h;
        y4c y4cVar = this.b;
        y4cVar.g(np4Var);
        y4cVar.d(ozcVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        ar9 ar9Var = this.c;
        long j3 = ar9Var.b;
        String str = ifc.a;
        long b0 = j + ifc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * ar9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
