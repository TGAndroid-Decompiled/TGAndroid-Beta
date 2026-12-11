package defpackage;

import java.math.RoundingMode;
public final class a5d implements b5d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final na4 a;
    public final dac b;
    public final uv9 c;
    public final int d;
    public final byte[] e;
    public final o58 f;
    public final int g;
    public final sr4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public a5d(na4 na4Var, dac dacVar, uv9 uv9Var) {
        int i;
        this.a = na4Var;
        this.b = dacVar;
        this.c = uv9Var;
        int i2 = uv9Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        o58 o58Var = new o58((byte[]) uv9Var.f);
        o58Var.t();
        int t = o58Var.t();
        this.d = t;
        int i3 = uv9Var.a;
        int i4 = uv9Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (uv9Var.d * i3)) + 1;
        if (t == i5) {
            int g = nkc.g(max, t);
            this.e = new byte[g * i4];
            this.f = new o58((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            rr4 rr4Var = new rr4();
            rr4Var.s = tl7.n("audio/raw");
            rr4Var.i = i6;
            rr4Var.j = i6;
            rr4Var.t = (max << 1) * i3;
            rr4Var.M = i3;
            int i7 = uv9Var.e;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            rr4Var.N = i;
            rr4Var.O = i2;
            rr4Var.P = 2;
            this.h = new sr4(rr4Var);
            return;
        }
        throw r58.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.kd3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5d.a(kd3, long):boolean");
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
        f5d f5dVar = new f5d(this.c, this.d, i, j);
        this.a.Q0(f5dVar);
        sr4 sr4Var = this.h;
        dac dacVar = this.b;
        dacVar.g(sr4Var);
        dacVar.d(f5dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        uv9 uv9Var = this.c;
        long j3 = uv9Var.b;
        String str = nkc.a;
        long b0 = j + nkc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * uv9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
