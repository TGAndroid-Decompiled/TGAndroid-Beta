package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class cn5 extends vs6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final ca3 G;
    public final ia3 H;
    public final z41 I;
    public final boolean J;
    public final boolean K;
    public final u2c L;
    public final ee3 M;
    public final List N;
    public final eu3 O;
    public final ds5 P;
    public final p68 Q;
    public final boolean R;
    public final boolean S;
    public z41 T;
    public co5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public fi9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public cn5(ee3 ee3Var, ca3 ca3Var, ia3 ia3Var, fs4 fs4Var, boolean z, ca3 ca3Var2, ia3 ia3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, u2c u2cVar, eu3 eu3Var, z41 z41Var, ds5 ds5Var, p68 p68Var, boolean z6, boolean z7, zo8 zo8Var, String str) {
        super(ca3Var, ia3Var, fs4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = ia3Var2;
        this.G = ca3Var2;
        this.W = ia3Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = u2cVar;
        this.K = z4;
        this.M = ee3Var;
        this.N = list;
        this.O = eu3Var;
        this.I = z41Var;
        this.P = ds5Var;
        this.Q = p68Var;
        this.c0 = z6;
        this.E = z7;
        uu5 uu5Var = wu5.b;
        this.Z = fi9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (f2e.c(str).startsWith("0x")) {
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
            za4 a = ((za4) z41Var.b).a();
            if ((a instanceof kgc) || (a instanceof dv4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        ia3 ia3Var = this.H;
        ca3 ca3Var = this.G;
        if (this.W) {
            ca3Var.getClass();
            ia3Var.getClass();
            e(ca3Var, ia3Var, this.S);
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

    public final void e(ca3 ca3Var, ia3 ia3Var, boolean z) {
        ia3 b;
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
            b = ia3Var;
        } else {
            b = ia3Var.b(i);
            z2 = false;
        }
        try {
            yd3 i2 = i(ca3Var, b);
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
                        ((za4) this.T.b).d(0L, 0L);
                    } else {
                        long j = ia3Var.f;
                        if (j != -1 && i2.d >= ia3Var.e + j) {
                            throw s68.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((za4) this.T.b).b(i2, z41.f) == 0);
            this.V = (int) (i2.d - ia3Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            gse.a(ca3Var);
            throw th;
        }
        gse.a(ca3Var);
    }

    public final int g(int i) {
        a7f.p(!this.c0);
        fi9 fi9Var = this.Z;
        if (i >= fi9Var.d) {
            return 0;
        }
        return ((Integer) fi9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.b0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.yd3 i(defpackage.ca3 r33, defpackage.ia3 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn5.i(ca3, ia3):yd3");
    }
}
