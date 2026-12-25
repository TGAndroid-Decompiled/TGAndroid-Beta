package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class ct5 extends rz6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final kc3 J;
    public final qc3 K;
    public final o61 L;
    public final boolean M;
    public final boolean N;
    public final kcc O;
    public final bh3 P;
    public final List Q;
    public final by3 R;
    public final dy5 S;
    public final yd8 T;
    public final boolean U;
    public final boolean V;
    public o61 W;
    public cu5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public zp9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public ct5(bh3 bh3Var, kc3 kc3Var, qc3 qc3Var, gx4 gx4Var, boolean z, kc3 kc3Var2, qc3 qc3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, kcc kccVar, by3 by3Var, o61 o61Var, dy5 dy5Var, yd8 yd8Var, boolean z6, boolean z7, jw8 jw8Var, String str) {
        super(kc3Var, qc3Var, gx4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = qc3Var2;
        this.J = kc3Var2;
        this.Z = qc3Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = kccVar;
        this.N = z4;
        this.P = bh3Var;
        this.Q = list;
        this.R = by3Var;
        this.L = o61Var;
        this.S = dy5Var;
        this.T = yd8Var;
        this.f0 = z6;
        this.H = z7;
        zv4 zv4Var = x06.b;
        this.c0 = zp9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] e(String str) {
        int i;
        if (ife.c(str).startsWith("0x")) {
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
        o61 o61Var;
        this.X.getClass();
        if (this.W == null && (o61Var = this.L) != null) {
            rf4 a = ((rf4) o61Var.b).a();
            if ((a instanceof gqc) || (a instanceof l05)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        qc3 qc3Var = this.K;
        kc3 kc3Var = this.J;
        if (this.Z) {
            kc3Var.getClass();
            qc3Var.getClass();
            d(kc3Var, qc3Var, this.V);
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

    public final void d(kc3 kc3Var, qc3 qc3Var, boolean z) {
        qc3 b;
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
            b = qc3Var;
        } else {
            b = qc3Var.b(i);
            z2 = false;
        }
        try {
            vg3 h = h(kc3Var, b);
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
                        ((rf4) this.W.b).d(0L, 0L);
                    } else {
                        long j = qc3Var.f;
                        if (j != -1 && h.d >= qc3Var.e + j) {
                            throw be8.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((rf4) this.W.b).b(h, o61.f) == 0);
            this.Y = (int) (h.d - qc3Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            w4f.a(kc3Var);
            throw th;
        }
        w4f.a(kc3Var);
    }

    public final int f(int i) {
        tjf.q(!this.f0);
        zp9 zp9Var = this.c0;
        if (i >= zp9Var.d) {
            return 0;
        }
        return ((Integer) zp9Var.get(i)).intValue();
    }

    public final boolean g() {
        if (this.e0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.vg3 h(defpackage.kc3 r33, defpackage.qc3 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct5.h(kc3, qc3):vg3");
    }

    @Override
    public final void i() {
        this.a0 = true;
    }
}
