package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class jj5 extends rg0 {
    public final ub3 i;
    public final pdd j;
    public final cj7 k;
    public final cs3 l;
    public final obf m;
    public final boolean n;
    public final boolean o;
    public final yb3 p;
    public final long q;
    public fv6 r;
    public t6c s;
    public lv6 t;

    static {
        mv6.a("media3.exoplayer.hls");
    }

    public jj5(lv6 lv6Var, pdd pddVar, ub3 ub3Var, cj7 cj7Var, cs3 cs3Var, obf obfVar, yb3 yb3Var, long j, boolean z, int i) {
        this.t = lv6Var;
        this.r = lv6Var.c;
        this.j = pddVar;
        this.i = ub3Var;
        this.k = cj7Var;
        this.l = cs3Var;
        this.m = obfVar;
        this.p = yb3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static dj5 u(sq5 sq5Var, long j) {
        dj5 dj5Var = null;
        for (int i = 0; i < sq5Var.size(); i++) {
            dj5 dj5Var2 = (dj5) sq5Var.get(i);
            if (dj5Var2.e > j) {
                break;
            }
            if (dj5Var2.x) {
                dj5Var = dj5Var2;
            }
        }
        return dj5Var;
    }

    @Override
    public final boolean a(lv6 lv6Var) {
        lv6 i = i();
        gv6 gv6Var = i.b;
        gv6Var.getClass();
        gv6 gv6Var2 = lv6Var.b;
        if (gv6Var2 != null && gv6Var2.a.equals(gv6Var.a) && gv6Var2.e.equals(gv6Var.e) && Objects.equals(gv6Var2.c, gv6Var.c) && i.c.equals(lv6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final ew6 c(a27 a27Var, wz6 wz6Var, long j) {
        kp b = b(a27Var);
        zr3 zr3Var = new zr3(this.d.c, 0, a27Var);
        t6c t6cVar = this.s;
        sj8 sj8Var = this.g;
        sj8Var.getClass();
        return new zi5(this.i, this.p, this.j, t6cVar, this.l, zr3Var, this.m, b, wz6Var, this.k, this.n, this.o ? 1 : 0, sj8Var);
    }

    @Override
    public final synchronized lv6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        yb3 yb3Var = this.p;
        wz6 wz6Var = yb3Var.h;
        if (wz6Var != null) {
            wz6Var.g();
        }
        l18 l18Var = yb3Var.x;
        if (l18Var == null) {
            Uri uri = yb3Var.I;
            if (uri != null) {
                yb3Var.i(uri);
                return;
            }
            return;
        }
        throw l18Var;
    }

    @Override
    public final void m(t6c t6cVar) {
        boolean z;
        this.s = t6cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        sj8 sj8Var = this.g;
        sj8Var.getClass();
        cs3 cs3Var = this.l;
        cs3Var.s(myLooper, sj8Var);
        cs3Var.a();
        kp b = b(null);
        gv6 gv6Var = i().b;
        gv6Var.getClass();
        Uri uri = gv6Var.a;
        xa3 xa3Var = this.h;
        xa3Var.getClass();
        Handler q = egc.q(null);
        yb3 yb3Var = this.p;
        yb3Var.n = q;
        yb3Var.f = b;
        yb3Var.r = this;
        yb3Var.s = xa3Var;
        Map map = Collections.EMPTY_MAP;
        u0f.l(uri, "The uri must be set.");
        n18 n18Var = new n18(((r73) yb3Var.a.b).createDataSource(), new z73(uri, 1, null, map, 0L, -1L, null, 1), 4, yb3Var.b.c());
        if (yb3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        wz6 wz6Var = new wz6("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        yb3Var.h = wz6Var;
        wz6Var.t0(n18Var, yb3Var, yb3Var.c.v3(n18Var.c));
    }

    @Override
    public final void q() {
        yb3 yb3Var = this.p;
        HashMap hashMap = yb3Var.d;
        yb3Var.I = null;
        yb3Var.J = null;
        yb3Var.w = null;
        xi5 xi5Var = yb3Var.y;
        if (xi5Var != null) {
            xi5Var.f();
        }
        yb3Var.E = null;
        yb3Var.F = null;
        yb3Var.G = null;
        yb3Var.H = null;
        yb3Var.x = null;
        yb3Var.M = -9223372036854775807L;
        yb3Var.h.c0(null);
        yb3Var.h = null;
        for (xb3 xb3Var : hashMap.values()) {
            for (wb3 wb3Var : xb3Var.b.values()) {
                wb3Var.c.c0(null);
            }
        }
        yb3Var.n.removeCallbacksAndMessages(null);
        yb3Var.n = null;
        yb3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(lv6 lv6Var) {
        this.t = lv6Var;
    }

    public final void v(ij5 ij5Var) {
        long j;
        long j2;
        long j3;
        zpa zpaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = ij5Var.p;
        boolean z3 = ij5Var.g;
        sq5 sq5Var = ij5Var.r;
        long j10 = ij5Var.u;
        long j11 = ij5Var.e;
        byte b = ij5Var.d;
        long j12 = ij5Var.h;
        if (z2) {
            j = egc.i0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        yb3 yb3Var = this.p;
        yb3Var.w.getClass();
        obf obfVar = new obf((byte) 20);
        if (yb3Var.L) {
            hj5 hj5Var = ij5Var.v;
            long j13 = hj5Var.c;
            long j14 = hj5Var.d;
            long j15 = j12 - yb3Var.M;
            boolean z4 = ij5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (ij5Var.p) {
                j5 = egc.T(egc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = egc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && ij5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * ij5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = egc.j(j7, j5, j17);
            fv6 fv6Var = i().c;
            boolean z5 = false;
            if (fv6Var.d == -3.4028235E38f && fv6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            ev6 a = this.r.a();
            a.a = egc.i0(j18);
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
            fv6 fv6Var2 = new fv6(a);
            this.r = fv6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - egc.T(fv6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                dj5 u = u(ij5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (sq5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    fj5 fj5Var = (fj5) sq5Var.get(egc.d(sq5Var, Long.valueOf(j11), true));
                    dj5 u2 = u(fj5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = fj5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && ij5Var.f) {
                z5 = true;
            }
            zpaVar = new zpa(j2, j, j4, ij5Var.u, j15, j9, true, !z4, z5, obfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !sq5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((fj5) sq5Var.get(egc.d(sq5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = ij5Var.u;
            zpaVar = new zpa(j2, j, j19, j19, 0L, j3, true, false, true, obfVar, i(), null);
        }
        n(zpaVar);
    }
}
