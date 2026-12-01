package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class vj5 extends kp6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final n83 G;
    public final t83 H;
    public final c41 I;
    public final boolean J;
    public final boolean K;
    public final uxb L;
    public final oc3 M;
    public final List N;
    public final os3 O;
    public final vo5 P;
    public final j28 Q;
    public final boolean R;
    public final boolean S;
    public c41 T;
    public vk5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public zd9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public vj5(oc3 oc3Var, n83 n83Var, t83 t83Var, jq4 jq4Var, boolean z, n83 n83Var2, t83 t83Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, uxb uxbVar, os3 os3Var, c41 c41Var, vo5 vo5Var, j28 j28Var, boolean z6, boolean z7, uk8 uk8Var, String str) {
        super(n83Var, t83Var, jq4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = t83Var2;
        this.G = n83Var2;
        this.W = t83Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = uxbVar;
        this.K = z4;
        this.M = oc3Var;
        this.N = list;
        this.O = os3Var;
        this.I = c41Var;
        this.P = vo5Var;
        this.Q = j28Var;
        this.c0 = z6;
        this.E = z7;
        mr5 mr5Var = or5.b;
        this.Z = zd9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (dxd.c(str).startsWith("0x")) {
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
        c41 c41Var;
        this.U.getClass();
        if (this.T == null && (c41Var = this.I) != null) {
            k94 a = ((k94) c41Var.b).a();
            if ((a instanceof ibc) || (a instanceof ft4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        t83 t83Var = this.H;
        n83 n83Var = this.G;
        if (this.W) {
            n83Var.getClass();
            t83Var.getClass();
            d(n83Var, t83Var, this.S);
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

    public final void d(n83 n83Var, t83 t83Var, boolean z) {
        t83 b;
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
            b = t83Var;
        } else {
            b = t83Var.b(i);
            z2 = false;
        }
        try {
            ic3 i2 = i(n83Var, b);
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
                        ((k94) this.T.b).d(0L, 0L);
                    } else {
                        long j = t83Var.f;
                        if (j != -1 && i2.d >= t83Var.e + j) {
                            throw m28.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((k94) this.T.b).b(i2, c41.f) == 0);
            this.V = (int) (i2.d - t83Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            zme.a(n83Var);
            throw th;
        }
        zme.a(n83Var);
    }

    @Override
    public final void e() {
        this.X = true;
    }

    public final int g(int i) {
        u1f.p(!this.c0);
        zd9 zd9Var = this.Z;
        if (i >= zd9Var.d) {
            return 0;
        }
        return ((Integer) zd9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.b0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.ic3 i(defpackage.n83 r33, defpackage.t83 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vj5.i(n83, t83):ic3");
    }
}
