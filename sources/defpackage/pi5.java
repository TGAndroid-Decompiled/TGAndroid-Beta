package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class pi5 extends do6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final p83 G;
    public final v83 H;
    public final q41 I;
    public final boolean J;
    public final boolean K;
    public final wvb L;
    public final qc3 M;
    public final List N;
    public final ps3 O;
    public final pn5 P;
    public final n08 Q;
    public final boolean R;
    public final boolean S;
    public q41 T;
    public pj5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public bc9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public pi5(qc3 qc3Var, p83 p83Var, v83 v83Var, np4 np4Var, boolean z, p83 p83Var2, v83 v83Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, wvb wvbVar, ps3 ps3Var, q41 q41Var, pn5 pn5Var, n08 n08Var, boolean z6, boolean z7, ti8 ti8Var, String str) {
        super(p83Var, v83Var, np4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = v83Var2;
        this.G = p83Var2;
        this.W = v83Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = wvbVar;
        this.K = z4;
        this.M = qc3Var;
        this.N = list;
        this.O = ps3Var;
        this.I = q41Var;
        this.P = pn5Var;
        this.Q = n08Var;
        this.c0 = z6;
        this.E = z7;
        iq5 iq5Var = kq5.b;
        this.Z = bc9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (wud.c(str).startsWith("0x")) {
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
        q41 q41Var;
        this.U.getClass();
        if (this.T == null && (q41Var = this.I) != null) {
            h94 a = ((h94) q41Var.b).a();
            if ((a instanceof k9c) || (a instanceof js4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        v83 v83Var = this.H;
        p83 p83Var = this.G;
        if (this.W) {
            p83Var.getClass();
            v83Var.getClass();
            e(p83Var, v83Var, this.S);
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

    public final void e(p83 p83Var, v83 v83Var, boolean z) {
        v83 b;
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
            b = v83Var;
        } else {
            b = v83Var.b(i);
            z2 = false;
        }
        try {
            kc3 i2 = i(p83Var, b);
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
                        ((h94) this.T.b).d(0L, 0L);
                    } else {
                        long j = v83Var.f;
                        if (j != -1 && i2.d >= v83Var.e + j) {
                            throw q08.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((h94) this.T.b).b(i2, q41.f) == 0);
            this.V = (int) (i2.d - v83Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            wje.a(p83Var);
            throw th;
        }
        wje.a(p83Var);
    }

    public final int g(int i) {
        kze.p(!this.c0);
        bc9 bc9Var = this.Z;
        if (i >= bc9Var.d) {
            return 0;
        }
        return ((Integer) bc9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.b0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.kc3 i(defpackage.p83 r33, defpackage.v83 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pi5.i(p83, v83):kc3");
    }
}
