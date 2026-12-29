package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class kn5 extends hu6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final i93 J;
    public final o93 K;
    public final i51 L;
    public final boolean M;
    public final boolean N;
    public final bre O;
    public final ae3 P;
    public final List Q;
    public final xu3 R;
    public final ls5 S;
    public final r88 T;
    public final boolean U;
    public final boolean V;
    public i51 W;
    public ko5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public gj9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public kn5(ae3 ae3Var, i93 i93Var, o93 o93Var, et4 et4Var, boolean z, i93 i93Var2, o93 o93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, bre breVar, xu3 xu3Var, i51 i51Var, ls5 ls5Var, r88 r88Var, boolean z6, boolean z7, mq8 mq8Var, String str) {
        super(i93Var, o93Var, et4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = o93Var2;
        this.J = i93Var2;
        this.Z = o93Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = breVar;
        this.N = z4;
        this.P = ae3Var;
        this.Q = list;
        this.R = xu3Var;
        this.L = i51Var;
        this.S = ls5Var;
        this.T = r88Var;
        this.f0 = z6;
        this.H = z7;
        yr4 yr4Var = fv5.b;
        this.c0 = gj9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (aug.c(str).startsWith("0x")) {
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
        i51 i51Var;
        this.X.getClass();
        if (this.W == null && (i51Var = this.L) != null) {
            xb4 a = ((xb4) i51Var.b).a();
            if ((a instanceof e5f) || (a instanceof iw4)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        o93 o93Var = this.K;
        i93 i93Var = this.J;
        if (this.Z) {
            i93Var.getClass();
            o93Var.getClass();
            d(i93Var, o93Var, this.V);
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

    public final void d(i93 i93Var, o93 o93Var, boolean z) {
        o93 b;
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
            b = o93Var;
        } else {
            b = o93Var.b(i);
            z2 = false;
        }
        try {
            td3 i2 = i(i93Var, b);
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
                        ((xb4) this.W.b).d(0L, 0L);
                    } else {
                        long j = o93Var.f;
                        if (j != -1 && i2.d >= o93Var.e + j) {
                            throw u88.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((xb4) this.W.b).b(i2, i51.f) == 0);
            this.Y = (int) (i2.d - o93Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            zjh.a(i93Var);
            throw th;
        }
        zjh.a(i93Var);
    }

    @Override
    public final void e() {
        this.a0 = true;
    }

    public final int g(int i) {
        wyh.q(!this.f0);
        gj9 gj9Var = this.c0;
        if (i >= gj9Var.d) {
            return 0;
        }
        return ((Integer) gj9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.e0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.td3 i(defpackage.i93 r33, defpackage.o93 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kn5.i(i93, o93):td3");
    }
}
