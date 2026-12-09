package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class im5 extends bs6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final q93 G;
    public final w93 H;
    public final z41 I;
    public final boolean J;
    public final boolean K;
    public final i1c L;
    public final sd3 M;
    public final List N;
    public final st3 O;
    public final jr5 P;
    public final z58 Q;
    public final boolean R;
    public final boolean S;
    public z41 T;
    public in5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public mh9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public im5(sd3 sd3Var, q93 q93Var, w93 w93Var, ur4 ur4Var, boolean z, q93 q93Var2, w93 w93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, i1c i1cVar, st3 st3Var, z41 z41Var, jr5 jr5Var, z58 z58Var, boolean z6, boolean z7, jo8 jo8Var, String str) {
        super(q93Var, w93Var, ur4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = w93Var2;
        this.G = q93Var2;
        this.W = w93Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = i1cVar;
        this.K = z4;
        this.M = sd3Var;
        this.N = list;
        this.O = st3Var;
        this.I = z41Var;
        this.P = jr5Var;
        this.Q = z58Var;
        this.c0 = z6;
        this.E = z7;
        au5 au5Var = cu5.b;
        this.Z = mh9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (t0e.c(str).startsWith("0x")) {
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
            ma4 a = ((ma4) z41Var.b).a();
            if ((a instanceof wec) || (a instanceof ru4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        w93 w93Var = this.H;
        q93 q93Var = this.G;
        if (this.W) {
            q93Var.getClass();
            w93Var.getClass();
            e(q93Var, w93Var, this.S);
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

    public final void e(q93 q93Var, w93 w93Var, boolean z) {
        w93 b;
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
            b = w93Var;
        } else {
            b = w93Var.b(i);
            z2 = false;
        }
        try {
            md3 i2 = i(q93Var, b);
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
                        ((ma4) this.T.b).d(0L, 0L);
                    } else {
                        long j = w93Var.f;
                        if (j != -1 && i2.d >= w93Var.e + j) {
                            throw c68.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((ma4) this.T.b).b(i2, z41.f) == 0);
            this.V = (int) (i2.d - w93Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            pqe.a(q93Var);
            throw th;
        }
        pqe.a(q93Var);
    }

    public final int g(int i) {
        p5f.p(!this.c0);
        mh9 mh9Var = this.Z;
        if (i >= mh9Var.d) {
            return 0;
        }
        return ((Integer) mh9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.b0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.md3 i(defpackage.q93 r33, defpackage.w93 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im5.i(q93, w93):md3");
    }
}
