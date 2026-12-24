package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class do5 extends bi0 {
    public final yd3 i;
    public final mnd j;
    public final mo7 k;
    public final qu3 l;
    public final llf m;
    public final boolean n;
    public final boolean o;
    public final de3 p;
    public final long q;
    public j07 r;
    public ufc s;
    public p07 t;

    static {
        q07.a("media3.exoplayer.hls");
    }

    public do5(p07 p07Var, mnd mndVar, yd3 yd3Var, mo7 mo7Var, qu3 qu3Var, llf llfVar, de3 de3Var, long j, boolean z, int i) {
        this.t = p07Var;
        this.r = p07Var.c;
        this.j = mndVar;
        this.i = yd3Var;
        this.k = mo7Var;
        this.l = qu3Var;
        this.m = llfVar;
        this.p = de3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static xn5 u(lv5 lv5Var, long j) {
        xn5 xn5Var = null;
        for (int i = 0; i < lv5Var.size(); i++) {
            xn5 xn5Var2 = (xn5) lv5Var.get(i);
            if (xn5Var2.e > j) {
                break;
            }
            if (xn5Var2.x) {
                xn5Var = xn5Var2;
            }
        }
        return xn5Var;
    }

    @Override
    public final boolean a(p07 p07Var) {
        p07 i = i();
        k07 k07Var = i.b;
        k07Var.getClass();
        k07 k07Var2 = p07Var.b;
        if (k07Var2 != null && k07Var2.a.equals(k07Var.a) && k07Var2.e.equals(k07Var.e) && Objects.equals(k07Var2.c, k07Var.c) && i.c.equals(p07Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final h17 c(f77 f77Var, ue3 ue3Var, long j) {
        kq b = b(f77Var);
        nu3 nu3Var = new nu3(this.d.c, 0, f77Var);
        ufc ufcVar = this.s;
        vq8 vq8Var = this.g;
        vq8Var.getClass();
        return new tn5(this.i, this.p, this.j, ufcVar, this.l, nu3Var, this.m, b, ue3Var, this.k, this.n, this.o ? 1 : 0, vq8Var);
    }

    @Override
    public final synchronized p07 i() {
        return this.t;
    }

    @Override
    public final void k() {
        de3 de3Var = this.p;
        b57 b57Var = de3Var.h;
        if (b57Var != null) {
            b57Var.f();
        }
        p88 p88Var = de3Var.x;
        if (p88Var == null) {
            Uri uri = de3Var.I;
            if (uri != null) {
                de3Var.j(uri);
                return;
            }
            return;
        }
        throw p88Var;
    }

    @Override
    public final void m(ufc ufcVar) {
        boolean z;
        this.s = ufcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        vq8 vq8Var = this.g;
        vq8Var.getClass();
        qu3 qu3Var = this.l;
        qu3Var.q(myLooper, vq8Var);
        qu3Var.a();
        kq b = b(null);
        k07 k07Var = i().b;
        k07Var.getClass();
        Uri uri = k07Var.a;
        bd3 bd3Var = this.h;
        bd3Var.getClass();
        Handler q = spc.q(null);
        de3 de3Var = this.p;
        de3Var.n = q;
        de3Var.f = b;
        de3Var.r = this;
        de3Var.s = bd3Var;
        Map map = Collections.EMPTY_MAP;
        vaf.l(uri, "The uri must be set.");
        r88 r88Var = new r88(((v93) de3Var.a.b).createDataSource(), new da3(uri, 1, null, map, 0L, -1L, null, 1), 4, de3Var.b.q());
        if (de3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        vaf.p(z);
        b57 b57Var = new b57("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        de3Var.h = b57Var;
        b57Var.x0(r88Var, de3Var, de3Var.c.v3(r88Var.c));
    }

    @Override
    public final void q() {
        de3 de3Var = this.p;
        HashMap hashMap = de3Var.d;
        de3Var.I = null;
        de3Var.J = null;
        de3Var.w = null;
        rn5 rn5Var = de3Var.y;
        if (rn5Var != null) {
            rn5Var.f();
        }
        de3Var.E = null;
        de3Var.F = null;
        de3Var.G = null;
        de3Var.H = null;
        de3Var.x = null;
        de3Var.M = -9223372036854775807L;
        de3Var.h.g0(null);
        de3Var.h = null;
        for (ce3 ce3Var : hashMap.values()) {
            for (be3 be3Var : ce3Var.b.values()) {
                be3Var.c.g0(null);
            }
        }
        de3Var.n.removeCallbacksAndMessages(null);
        de3Var.n = null;
        de3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(p07 p07Var) {
        this.t = p07Var;
    }

    public final void v(co5 co5Var) {
        long j;
        long j2;
        long j3;
        zxa zxaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = co5Var.p;
        boolean z3 = co5Var.g;
        lv5 lv5Var = co5Var.r;
        long j10 = co5Var.u;
        long j11 = co5Var.e;
        byte b = co5Var.d;
        long j12 = co5Var.h;
        if (z2) {
            j = spc.i0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        de3 de3Var = this.p;
        de3Var.w.getClass();
        llf llfVar = new llf((byte) 20);
        if (de3Var.L) {
            bo5 bo5Var = co5Var.v;
            long j13 = bo5Var.c;
            long j14 = bo5Var.d;
            long j15 = j12 - de3Var.M;
            boolean z4 = co5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (co5Var.p) {
                j5 = spc.T(spc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = spc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && co5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * co5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = spc.j(j7, j5, j17);
            j07 j07Var = i().c;
            boolean z5 = false;
            if (j07Var.d == -3.4028235E38f && j07Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            i07 a = this.r.a();
            a.a = spc.i0(j18);
            float f2 = 1.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = this.r.d;
            }
            a.d = f;
            if (!z) {
                f2 = this.r.e;
            }
            a.e = f2;
            j07 j07Var2 = new j07(a);
            this.r = j07Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - spc.T(j07Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                xn5 u = u(co5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (lv5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    zn5 zn5Var = (zn5) lv5Var.get(spc.d(lv5Var, Long.valueOf(j11), true));
                    xn5 u2 = u(zn5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = zn5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && co5Var.f) {
                z5 = true;
            }
            zxaVar = new zxa(j2, j, j4, co5Var.u, j15, j9, true, !z4, z5, llfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !lv5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((zn5) lv5Var.get(spc.d(lv5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = co5Var.u;
            zxaVar = new zxa(j2, j, j19, j19, 0L, j3, true, false, true, llfVar, i(), null);
        }
        n(zxaVar);
    }
}
