package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class rk5 extends fq6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final h93 G;
    public final n93 H;
    public final p41 I;
    public final boolean J;
    public final boolean K;
    public final ryb L;
    public final id3 M;
    public final List N;
    public final jt3 O;
    public final rp5 P;
    public final d38 Q;
    public final boolean R;
    public final boolean S;
    public p41 T;
    public rl5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public te9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public rk5(id3 id3Var, h93 h93Var, n93 n93Var, er4 er4Var, boolean z, h93 h93Var2, n93 n93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, ryb rybVar, jt3 jt3Var, p41 p41Var, rp5 rp5Var, d38 d38Var, boolean z6, boolean z7, ol8 ol8Var, String str) {
        super(h93Var, n93Var, er4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = n93Var2;
        this.G = h93Var2;
        this.W = n93Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = rybVar;
        this.K = z4;
        this.M = id3Var;
        this.N = list;
        this.O = jt3Var;
        this.I = p41Var;
        this.P = rp5Var;
        this.Q = d38Var;
        this.c0 = z6;
        this.E = z7;
        is5 is5Var = ks5.b;
        this.Z = te9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (gyd.c(str).startsWith("0x")) {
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
        p41 p41Var;
        this.U.getClass();
        if (this.T == null && (p41Var = this.I) != null) {
            fa4 a = ((fa4) p41Var.b).a();
            if ((a instanceof hcc) || (a instanceof au4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        n93 n93Var = this.H;
        h93 h93Var = this.G;
        if (this.W) {
            h93Var.getClass();
            n93Var.getClass();
            d(h93Var, n93Var, this.S);
            this.V = 0;
            this.W = false;
        }
        if (!this.X) {
            if (!this.K) {
                d(this.r, this.b, this.R);
            }
            this.Y = !this.X;
        }
    }

    public final void d(h93 h93Var, n93 n93Var, boolean z) {
        n93 b;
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
            b = n93Var;
        } else {
            b = n93Var.b(i);
            z2 = false;
        }
        try {
            cd3 i2 = i(h93Var, b);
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
                        ((fa4) this.T.b).d(0L, 0L);
                    } else {
                        long j = n93Var.f;
                        if (j != -1 && i2.d >= n93Var.e + j) {
                            throw g38.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((fa4) this.T.b).b(i2, p41.f) == 0);
            this.V = (int) (i2.d - n93Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            boe.a(h93Var);
            throw th;
        }
        boe.a(h93Var);
    }

    @Override
    public final void e() {
        this.X = true;
    }

    public final int g(int i) {
        v2f.p(!this.c0);
        te9 te9Var = this.Z;
        if (i >= te9Var.d) {
            return 0;
        }
        return ((Integer) te9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.b0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.cd3 i(defpackage.h93 r33, defpackage.n93 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.i(h93, n93):cd3");
    }
}
