package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class gk5 extends kq6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final t73 J;
    public final z73 K;
    public final w41 L;
    public final boolean M;
    public final boolean N;
    public final yze O;
    public final kc3 P;
    public final List Q;
    public final ht3 R;
    public final ep5 S;
    public final h48 T;
    public final boolean U;
    public final boolean V;
    public w41 W;
    public gl5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public wd9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public gk5(kc3 kc3Var, t73 t73Var, z73 z73Var, qq4 qq4Var, boolean z, t73 t73Var2, z73 z73Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, yze yzeVar, ht3 ht3Var, w41 w41Var, ep5 ep5Var, h48 h48Var, boolean z6, boolean z7, sl8 sl8Var, String str) {
        super(t73Var, z73Var, qq4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = z73Var2;
        this.J = t73Var2;
        this.Z = z73Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = yzeVar;
        this.N = z4;
        this.P = kc3Var;
        this.Q = list;
        this.R = ht3Var;
        this.L = w41Var;
        this.S = ep5Var;
        this.T = h48Var;
        this.f0 = z6;
        this.H = z7;
        mp4 mp4Var = vr5.b;
        this.c0 = wd9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (r1h.c(str).startsWith("0x")) {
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
        w41 w41Var;
        this.X.getClass();
        if (this.W == null && (w41Var = this.L) != null) {
            w94 a = ((w94) w41Var.b).a();
            if ((a instanceof kdf) || (a instanceof st4)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        z73 z73Var = this.K;
        t73 t73Var = this.J;
        if (this.Z) {
            t73Var.getClass();
            z73Var.getClass();
            e(t73Var, z73Var, this.V);
            this.Y = 0;
            this.Z = false;
        }
        if (!this.a0) {
            if (!this.N) {
                e(this.r, this.b, this.U);
            }
            this.b0 = !this.a0;
        }
    }

    @Override
    public final void b() {
        this.a0 = true;
    }

    public final void e(t73 t73Var, z73 z73Var, boolean z) {
        z73 b;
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
            b = z73Var;
        } else {
            b = z73Var.b(i);
            z2 = false;
        }
        try {
            ec3 i2 = i(t73Var, b);
            if (z2) {
                i2.j(this.Y, false);
            }
            do {
                try {
                    if (this.a0) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.d.f & 16384) != 0) {
                        ((w94) this.W.b).d(0L, 0L);
                    } else {
                        long j = z73Var.f;
                        if (j != -1 && i2.d >= z73Var.e + j) {
                            throw k48.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((w94) this.W.b).b(i2, w41.f) == 0);
            this.Y = (int) (i2.d - z73Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            fsh.a(t73Var);
            throw th;
        }
        fsh.a(t73Var);
    }

    public final int g(int i) {
        a7i.q(!this.f0);
        wd9 wd9Var = this.c0;
        if (i >= wd9Var.d) {
            return 0;
        }
        return ((Integer) wd9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.e0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.ec3 i(defpackage.t73 r33, defpackage.z73 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk5.i(t73, z73):ec3");
    }
}
