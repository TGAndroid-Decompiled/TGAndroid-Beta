package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class el5 extends wq6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final l93 G;
    public final r93 H;
    public final u41 I;
    public final boolean J;
    public final boolean K;
    public final o0c L;
    public final nd3 M;
    public final List N;
    public final ot3 O;
    public final fq5 P;
    public final r48 Q;
    public final boolean R;
    public final boolean S;
    public u41 T;
    public em5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public ig9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public el5(nd3 nd3Var, l93 l93Var, r93 r93Var, or4 or4Var, boolean z, l93 l93Var2, r93 r93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, o0c o0cVar, ot3 ot3Var, u41 u41Var, fq5 fq5Var, r48 r48Var, boolean z6, boolean z7, cn8 cn8Var, String str) {
        super(l93Var, r93Var, or4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = r93Var2;
        this.G = l93Var2;
        this.W = r93Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = o0cVar;
        this.K = z4;
        this.M = nd3Var;
        this.N = list;
        this.O = ot3Var;
        this.I = u41Var;
        this.P = fq5Var;
        this.Q = r48Var;
        this.c0 = z6;
        this.E = z7;
        ws5 ws5Var = ys5.b;
        this.Z = ig9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (a0e.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        if (byteArray.length > 16) {
            i = byteArray.length - 16;
        } else {
            i = 0;
        }
        System.arraycopy(byteArray, i, bArr, (16 - byteArray.length) + i, byteArray.length - i);
        return bArr;
    }

    @Override
    public final void a() {
        u41 u41Var;
        this.U.getClass();
        if (this.T == null && (u41Var = this.I) != null) {
            ia4 a = ((ia4) u41Var.b).a();
            if ((a instanceof cec) || (a instanceof mu4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        r93 r93Var = this.H;
        l93 l93Var = this.G;
        if (this.W) {
            l93Var.getClass();
            r93Var.getClass();
            e(l93Var, r93Var, this.S);
            this.V = 0;
            this.W = false;
        }
        if (!this.X) {
            if (!this.K) {
                e(this.r, this.b, this.R);
            }
            this.Y = !this.X;
        }
    }

    @Override
    public final void c() {
        this.X = true;
    }

    public final void e(l93 l93Var, r93 r93Var, boolean z) {
        r93 b;
        boolean z2;
        boolean z3;
        int i = this.V;
        if (z) {
            if (i != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            z2 = z3;
            b = r93Var;
        } else {
            b = r93Var.b(i);
            z2 = false;
        }
        try {
            hd3 i2 = i(l93Var, b);
            if (z2) {
                i2.l(this.V, false);
            }
            do {
                try {
                    if (this.X) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.d.f & 16384) != 0) {
                        ((ia4) this.T.b).d(0L, 0L);
                    } else {
                        long j = r93Var.f;
                        if (j != -1 && i2.d >= r93Var.e + j) {
                            throw u48.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((ia4) this.T.b).b(i2, u41.f) == 0);
            this.V = (int) (i2.d - r93Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            wpe.a(l93Var);
            throw th;
        }
        wpe.a(l93Var);
    }

    public final int g(int i) {
        u4f.p(!this.c0);
        ig9 ig9Var = this.Z;
        if (i >= ig9Var.d) {
            return 0;
        }
        return ((Integer) ig9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.b0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.hd3 i(defpackage.l93 r33, defpackage.r93 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el5.i(l93, r93):hd3");
    }
}
