package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class sn5 extends cu6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final x93 G;
    public final da3 H;
    public final w41 I;
    public final boolean J;
    public final boolean K;
    public final w5c L;
    public final yd3 M;
    public final List N;
    public final iu3 O;
    public final ts5 P;
    public final m88 Q;
    public final boolean R;
    public final boolean S;
    public w41 T;
    public so5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public gk9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public sn5(yd3 yd3Var, x93 x93Var, da3 da3Var, is4 is4Var, boolean z, x93 x93Var2, da3 da3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, w5c w5cVar, iu3 iu3Var, w41 w41Var, ts5 ts5Var, m88 m88Var, boolean z6, boolean z7, vq8 vq8Var, String str) {
        super(x93Var, da3Var, is4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = da3Var2;
        this.G = x93Var2;
        this.W = da3Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = w5cVar;
        this.K = z4;
        this.M = yd3Var;
        this.N = list;
        this.O = iu3Var;
        this.I = w41Var;
        this.P = ts5Var;
        this.Q = m88Var;
        this.c0 = z6;
        this.E = z7;
        jv5 jv5Var = lv5.b;
        this.Z = gk9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (b6e.c(str).startsWith("0x")) {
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
        w41 w41Var;
        this.U.getClass();
        if (this.T == null && (w41Var = this.I) != null) {
            za4 a = ((za4) w41Var.b).a();
            if ((a instanceof jjc) || (a instanceof nv4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        da3 da3Var = this.H;
        x93 x93Var = this.G;
        if (this.W) {
            x93Var.getClass();
            da3Var.getClass();
            e(x93Var, da3Var, this.S);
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

    public final void e(x93 x93Var, da3 da3Var, boolean z) {
        da3 b;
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
            b = da3Var;
        } else {
            b = da3Var.b(i);
            z2 = false;
        }
        try {
            sd3 i2 = i(x93Var, b);
            if (z2) {
                i2.m(this.V, false);
            }
            do {
                try {
                    if (this.X) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.d.f & 16384) != 0) {
                        ((za4) this.T.b).d(0L, 0L);
                    } else {
                        long j = da3Var.f;
                        if (j != -1 && i2.d >= da3Var.e + j) {
                            throw p88.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((za4) this.T.b).b(i2, w41.f) == 0);
            this.V = (int) (i2.d - da3Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            pve.a(x93Var);
            throw th;
        }
        pve.a(x93Var);
    }

    public final int g(int i) {
        vaf.p(!this.c0);
        gk9 gk9Var = this.Z;
        if (i >= gk9Var.d) {
            return 0;
        }
        return ((Integer) gk9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.b0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.sd3 i(defpackage.x93 r33, defpackage.da3 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn5.i(x93, da3):sd3");
    }
}
