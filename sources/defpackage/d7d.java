package defpackage;

import java.math.RoundingMode;
public final class d7d implements e7d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final db4 a;
    public final dcc b;
    public final ex9 c;
    public final int d;
    public final byte[] e;
    public final s68 f;
    public final int g;
    public final hs4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public d7d(db4 db4Var, dcc dccVar, ex9 ex9Var) {
        int i;
        this.a = db4Var;
        this.b = dccVar;
        this.c = ex9Var;
        int i2 = ex9Var.b;
        int max = Math.max(1, i2 / 10);
        this.g = max;
        s68 s68Var = new s68((byte[]) ex9Var.f);
        s68Var.t();
        int t = s68Var.t();
        this.d = t;
        int i3 = ex9Var.a;
        int i4 = ex9Var.c;
        int i5 = (((i4 - (i3 << 2)) << 3) / (ex9Var.d * i3)) + 1;
        if (t == i5) {
            int g = nmc.g(max, t);
            this.e = new byte[g * i4];
            this.f = new s68((t << 1) * i3 * g);
            int i6 = ((i4 * i2) << 3) / t;
            gs4 gs4Var = new gs4();
            gs4Var.s = tm7.n("audio/raw");
            gs4Var.i = i6;
            gs4Var.j = i6;
            gs4Var.t = (max << 1) * i3;
            gs4Var.M = i3;
            int i7 = ex9Var.e;
            if (i7 == 0) {
                i = -1;
            } else {
                i = i7 << 2;
            }
            gs4Var.N = i;
            gs4Var.O = i2;
            gs4Var.P = 2;
            this.h = new hs4(gs4Var);
            return;
        }
        throw v68.a("Expected frames per block: " + i5 + "; got: " + t, null);
    }

    @Override
    public final boolean a(defpackage.yd3 r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7d.a(yd3, long):boolean");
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
        i7d i7dVar = new i7d(this.c, this.d, i, j);
        this.a.w0(i7dVar);
        hs4 hs4Var = this.h;
        dcc dccVar = this.b;
        dccVar.g(hs4Var);
        dccVar.d(i7dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        ex9 ex9Var = this.c;
        long j3 = ex9Var.b;
        String str = nmc.a;
        long b0 = j + nmc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * ex9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
