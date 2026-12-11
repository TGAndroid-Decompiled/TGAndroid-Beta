package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class hm5 extends as6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final o93 G;
    public final u93 H;
    public final z41 I;
    public final boolean J;
    public final boolean K;
    public final d1c L;
    public final qd3 M;
    public final List N;
    public final qt3 O;
    public final ir5 P;
    public final o58 Q;
    public final boolean R;
    public final boolean S;
    public z41 T;
    public hn5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public dh9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public hm5(qd3 qd3Var, o93 o93Var, u93 u93Var, sr4 sr4Var, boolean z, o93 o93Var2, u93 u93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, d1c d1cVar, qt3 qt3Var, z41 z41Var, ir5 ir5Var, o58 o58Var, boolean z6, boolean z7, zn8 zn8Var, String str) {
        super(o93Var, u93Var, sr4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = u93Var2;
        this.G = o93Var2;
        this.W = u93Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = d1cVar;
        this.K = z4;
        this.M = qd3Var;
        this.N = list;
        this.O = qt3Var;
        this.I = z41Var;
        this.P = ir5Var;
        this.Q = o58Var;
        this.c0 = z6;
        this.E = z7;
        zt5 zt5Var = bu5.b;
        this.Z = dh9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (m0e.c(str).startsWith("0x")) {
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
        z41 z41Var;
        this.U.getClass();
        if (this.T == null && (z41Var = this.I) != null) {
            la4 a = ((la4) z41Var.b).a();
            if ((a instanceof rec) || (a instanceof pu4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        u93 u93Var = this.H;
        o93 o93Var = this.G;
        if (this.W) {
            o93Var.getClass();
            u93Var.getClass();
            e(o93Var, u93Var, this.S);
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

    public final void e(o93 o93Var, u93 u93Var, boolean z) {
        u93 b;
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
            b = u93Var;
        } else {
            b = u93Var.b(i);
            z2 = false;
        }
        try {
            kd3 i2 = i(o93Var, b);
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
                        ((la4) this.T.b).d(0L, 0L);
                    } else {
                        long j = u93Var.f;
                        if (j != -1 && i2.d >= u93Var.e + j) {
                            throw r58.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((la4) this.T.b).b(i2, z41.f) == 0);
            this.V = (int) (i2.d - u93Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            hqe.a(o93Var);
            throw th;
        }
        hqe.a(o93Var);
    }

    public final int g(int i) {
        g5f.p(!this.c0);
        dh9 dh9Var = this.Z;
        if (i >= dh9Var.d) {
            return 0;
        }
        return ((Integer) dh9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.b0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.kd3 i(defpackage.o93 r33, defpackage.u93 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm5.i(o93, u93):kd3");
    }
}
