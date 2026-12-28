package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class in5 extends at6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final h93 J;
    public final n93 K;
    public final h51 L;
    public final boolean M;
    public final boolean N;
    public final aoe O;
    public final zd3 P;
    public final List Q;
    public final wu3 R;
    public final js5 S;
    public final z68 T;
    public final boolean U;
    public final boolean V;
    public h51 W;
    public io5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public oh9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public in5(zd3 zd3Var, h93 h93Var, n93 n93Var, dt4 dt4Var, boolean z, h93 h93Var2, n93 n93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, aoe aoeVar, wu3 wu3Var, h51 h51Var, js5 js5Var, z68 z68Var, boolean z6, boolean z7, uo8 uo8Var, String str) {
        super(h93Var, n93Var, dt4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = n93Var2;
        this.J = h93Var2;
        this.Z = n93Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = aoeVar;
        this.N = z4;
        this.P = zd3Var;
        this.Q = list;
        this.R = wu3Var;
        this.L = h51Var;
        this.S = js5Var;
        this.T = z68Var;
        this.f0 = z6;
        this.H = z7;
        xr4 xr4Var = dv5.b;
        this.c0 = oh9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (iqg.c(str).startsWith("0x")) {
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
        h51 h51Var;
        this.X.getClass();
        if (this.W == null && (h51Var = this.L) != null) {
            wb4 a = ((wb4) h51Var.b).a();
            if ((a instanceof m1f) || (a instanceof hw4)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        n93 n93Var = this.K;
        h93 h93Var = this.J;
        if (this.Z) {
            h93Var.getClass();
            n93Var.getClass();
            d(h93Var, n93Var, this.V);
            this.Y = 0;
            this.Z = false;
        }
        if (!this.a0) {
            if (!this.N) {
                d(this.r, this.b, this.U);
            }
            this.b0 = !this.a0;
        }
    }

    public final void d(h93 h93Var, n93 n93Var, boolean z) {
        n93 b;
        boolean z2;
        boolean z3;
        int i = this.Y;
        if (z) {
            if (i != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            z2 = z3;
            b = n93Var;
        } else {
            b = n93Var.b(i);
            z2 = false;
        }
        try {
            sd3 i2 = i(h93Var, b);
            if (z2) {
                i2.h(this.Y, false);
            }
            do {
                try {
                    if (this.a0) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.d.f & 16384) != 0) {
                        ((wb4) this.W.b).d(0L, 0L);
                    } else {
                        long j = n93Var.f;
                        if (j != -1 && i2.d >= n93Var.e + j) {
                            throw c78.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((wb4) this.W.b).b(i2, h51.f) == 0);
            this.Y = (int) (i2.d - n93Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            ggh.a(h93Var);
            throw th;
        }
        ggh.a(h93Var);
    }

    @Override
    public final void e() {
        this.a0 = true;
    }

    public final int g(int i) {
        evh.q(!this.f0);
        oh9 oh9Var = this.c0;
        if (i >= oh9Var.d) {
            return 0;
        }
        return ((Integer) oh9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.e0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.sd3 i(defpackage.h93 r33, defpackage.n93 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in5.i(h93, n93):sd3");
    }
}
