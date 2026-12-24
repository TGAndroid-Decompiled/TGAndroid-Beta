package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class gt5 extends g07 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final mc3 J;
    public final sc3 K;
    public final q61 L;
    public final boolean M;
    public final boolean N;
    public final udc O;
    public final dh3 P;
    public final List Q;
    public final dy3 R;
    public final hy5 S;
    public final ye8 T;
    public final boolean U;
    public final boolean V;
    public q61 W;
    public gu5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public zq9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public gt5(dh3 dh3Var, mc3 mc3Var, sc3 sc3Var, ix4 ix4Var, boolean z, mc3 mc3Var2, sc3 sc3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, udc udcVar, dy3 dy3Var, q61 q61Var, hy5 hy5Var, ye8 ye8Var, boolean z6, boolean z7, jx8 jx8Var, String str) {
        super(mc3Var, sc3Var, ix4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = sc3Var2;
        this.J = mc3Var2;
        this.Z = sc3Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = udcVar;
        this.N = z4;
        this.P = dh3Var;
        this.Q = list;
        this.R = dy3Var;
        this.L = q61Var;
        this.S = hy5Var;
        this.T = ye8Var;
        this.f0 = z6;
        this.H = z7;
        bw4 bw4Var = b16.b;
        this.c0 = zq9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] e(String str) {
        int i;
        if (mge.c(str).startsWith("0x")) {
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
        q61 q61Var;
        this.X.getClass();
        if (this.W == null && (q61Var = this.L) != null) {
            tf4 a = ((tf4) q61Var.b).a();
            if ((a instanceof prc) || (a instanceof n05)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        sc3 sc3Var = this.K;
        mc3 mc3Var = this.J;
        if (this.Z) {
            mc3Var.getClass();
            sc3Var.getClass();
            d(mc3Var, sc3Var, this.V);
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

    public final void d(mc3 mc3Var, sc3 sc3Var, boolean z) {
        sc3 b;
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
            b = sc3Var;
        } else {
            b = sc3Var.b(i);
            z2 = false;
        }
        try {
            xg3 h = h(mc3Var, b);
            if (z2) {
                h.i(this.Y, false);
            }
            do {
                try {
                    if (this.a0) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.d.f & 16384) != 0) {
                        ((tf4) this.W.b).d(0L, 0L);
                    } else {
                        long j = sc3Var.f;
                        if (j != -1 && h.d >= sc3Var.e + j) {
                            throw bf8.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((tf4) this.W.b).b(h, q61.f) == 0);
            this.Y = (int) (h.d - sc3Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            b6f.a(mc3Var);
            throw th;
        }
        b6f.a(mc3Var);
    }

    public final int f(int i) {
        alf.q(!this.f0);
        zq9 zq9Var = this.c0;
        if (i >= zq9Var.d) {
            return 0;
        }
        return ((Integer) zq9Var.get(i)).intValue();
    }

    public final boolean g() {
        if (this.e0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.xg3 h(defpackage.mc3 r33, defpackage.sc3 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt5.h(mc3, sc3):xg3");
    }

    @Override
    public final void i() {
        this.a0 = true;
    }
}
