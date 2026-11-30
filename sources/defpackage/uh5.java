package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class uh5 extends kn6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final q73 G;
    public final w73 H;
    public final r31 I;
    public final boolean J;
    public final boolean K;
    public final kvb L;
    public final rb3 M;
    public final List N;
    public final rr3 O;
    public final um5 P;
    public final b08 Q;
    public final boolean R;
    public final boolean S;
    public r31 T;
    public ui5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public rb9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public uh5(rb3 rb3Var, q73 q73Var, w73 w73Var, ip4 ip4Var, boolean z, q73 q73Var2, w73 w73Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, kvb kvbVar, rr3 rr3Var, r31 r31Var, um5 um5Var, b08 b08Var, boolean z6, boolean z7, ki8 ki8Var, String str) {
        super(q73Var, w73Var, ip4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = w73Var2;
        this.G = q73Var2;
        this.W = w73Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = kvbVar;
        this.K = z4;
        this.M = rb3Var;
        this.N = list;
        this.O = rr3Var;
        this.I = r31Var;
        this.P = um5Var;
        this.Q = b08Var;
        this.c0 = z6;
        this.E = z7;
        mp5 mp5Var = op5.b;
        this.Z = rb9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (gud.c(str).startsWith("0x")) {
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
        r31 r31Var;
        this.U.getClass();
        if (this.T == null && (r31Var = this.I) != null) {
            n84 a = ((n84) r31Var.b).a();
            if ((a instanceof z8c) || (a instanceof es4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        w73 w73Var = this.H;
        q73 q73Var = this.G;
        if (this.W) {
            q73Var.getClass();
            w73Var.getClass();
            e(q73Var, w73Var, this.S);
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

    public final void e(q73 q73Var, w73 w73Var, boolean z) {
        w73 b;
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
            b = w73Var;
        } else {
            b = w73Var.b(i);
            z2 = false;
        }
        try {
            lb3 i2 = i(q73Var, b);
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
                        ((n84) this.T.b).d(0L, 0L);
                    } else {
                        long j = w73Var.f;
                        if (j != -1 && i2.d >= w73Var.e + j) {
                            throw e08.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((n84) this.T.b).b(i2, r31.f) == 0);
            this.V = (int) (i2.d - w73Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            ije.a(q73Var);
            throw th;
        }
        ije.a(q73Var);
    }

    public final int g(int i) {
        yye.p(!this.c0);
        rb9 rb9Var = this.Z;
        if (i >= rb9Var.d) {
            return 0;
        }
        return ((Integer) rb9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.b0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.lb3 i(defpackage.q73 r33, defpackage.w73 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh5.i(q73, w73):lb3");
    }
}
