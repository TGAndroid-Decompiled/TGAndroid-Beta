package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class al5 extends ph0 {
    public final hd3 i;
    public final uu2 j;
    public final wk7 k;
    public final qt3 l;
    public final qdf m;
    public final boolean n;
    public final boolean o;
    public final ld3 p;
    public final long q;
    public vw6 r;
    public s8c s;
    public bx6 t;

    static {
        cx6.a("media3.exoplayer.hls");
    }

    public al5(bx6 bx6Var, uu2 uu2Var, hd3 hd3Var, wk7 wk7Var, qt3 qt3Var, qdf qdfVar, ld3 ld3Var, long j, boolean z, int i) {
        this.t = bx6Var;
        this.r = bx6Var.c;
        this.j = uu2Var;
        this.i = hd3Var;
        this.k = wk7Var;
        this.l = qt3Var;
        this.m = qdfVar;
        this.p = ld3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static uk5 u(is5 is5Var, long j) {
        uk5 uk5Var = null;
        for (int i = 0; i < is5Var.size(); i++) {
            uk5 uk5Var2 = (uk5) is5Var.get(i);
            if (uk5Var2.e > j) {
                break;
            }
            if (uk5Var2.x) {
                uk5Var = uk5Var2;
            }
        }
        return uk5Var;
    }

    @Override
    public final boolean a(bx6 bx6Var) {
        bx6 i = i();
        ww6 ww6Var = i.b;
        ww6Var.getClass();
        ww6 ww6Var2 = bx6Var.b;
        if (ww6Var2 != null && ww6Var2.a.equals(ww6Var.a) && ww6Var2.e.equals(ww6Var.e) && Objects.equals(ww6Var2.c, ww6Var.c) && i.c.equals(bx6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final tx6 c(r37 r37Var, n17 n17Var, long j) {
        wp b = b(r37Var);
        nt3 nt3Var = new nt3(this.d.c, 0, r37Var);
        s8c s8cVar = this.s;
        nl8 nl8Var = this.g;
        nl8Var.getClass();
        return new qk5(this.i, this.p, this.j, s8cVar, this.l, nt3Var, this.m, b, n17Var, this.k, this.n, this.o ? 1 : 0, nl8Var);
    }

    @Override
    public final synchronized bx6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        ld3 ld3Var = this.p;
        n17 n17Var = ld3Var.h;
        if (n17Var != null) {
            n17Var.g();
        }
        f38 f38Var = ld3Var.x;
        if (f38Var == null) {
            Uri uri = ld3Var.I;
            if (uri != null) {
                ld3Var.i(uri);
                return;
            }
            return;
        }
        throw f38Var;
    }

    @Override
    public final void m(s8c s8cVar) {
        boolean z;
        this.s = s8cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        nl8 nl8Var = this.g;
        nl8Var.getClass();
        qt3 qt3Var = this.l;
        qt3Var.s(myLooper, nl8Var);
        qt3Var.a();
        wp b = b(null);
        ww6 ww6Var = i().b;
        ww6Var.getClass();
        Uri uri = ww6Var.a;
        kc3 kc3Var = this.h;
        kc3Var.getClass();
        Handler q = gic.q(null);
        ld3 ld3Var = this.p;
        ld3Var.n = q;
        ld3Var.f = b;
        ld3Var.r = this;
        ld3Var.s = kc3Var;
        Map map = Collections.EMPTY_MAP;
        v2f.l(uri, "The uri must be set.");
        h38 h38Var = new h38(((e93) ld3Var.a.a).createDataSource(), new m93(uri, 1, null, map, 0L, -1L, null, 1), 4, ld3Var.b.q());
        if (ld3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        n17 n17Var = new n17("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ld3Var.h = n17Var;
        n17Var.y0(h38Var, ld3Var, ld3Var.c.v3(h38Var.c));
    }

    @Override
    public final void q() {
        ld3 ld3Var = this.p;
        HashMap hashMap = ld3Var.d;
        ld3Var.I = null;
        ld3Var.J = null;
        ld3Var.w = null;
        ok5 ok5Var = ld3Var.y;
        if (ok5Var != null) {
            ok5Var.f();
        }
        ld3Var.E = null;
        ld3Var.F = null;
        ld3Var.G = null;
        ld3Var.H = null;
        ld3Var.x = null;
        ld3Var.M = -9223372036854775807L;
        ld3Var.h.h0(null);
        ld3Var.h = null;
        for (kd3 kd3Var : hashMap.values()) {
            for (jd3 jd3Var : kd3Var.b.values()) {
                jd3Var.c.h0(null);
            }
        }
        ld3Var.n.removeCallbacksAndMessages(null);
        ld3Var.n = null;
        ld3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(bx6 bx6Var) {
        this.t = bx6Var;
    }

    public final void v(zk5 zk5Var) {
        long j;
        long j2;
        long j3;
        vra vraVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = zk5Var.p;
        boolean z3 = zk5Var.g;
        is5 is5Var = zk5Var.r;
        long j10 = zk5Var.u;
        long j11 = zk5Var.e;
        byte b = zk5Var.d;
        long j12 = zk5Var.h;
        if (z2) {
            j = gic.i0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        ld3 ld3Var = this.p;
        ld3Var.w.getClass();
        qdf qdfVar = new qdf((byte) 20);
        if (ld3Var.L) {
            yk5 yk5Var = zk5Var.v;
            long j13 = yk5Var.c;
            long j14 = yk5Var.d;
            long j15 = j12 - ld3Var.M;
            boolean z4 = zk5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (zk5Var.p) {
                j5 = gic.T(gic.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = gic.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && zk5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * zk5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = gic.j(j7, j5, j17);
            vw6 vw6Var = i().c;
            boolean z5 = false;
            if (vw6Var.d == -3.4028235E38f && vw6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            uw6 a = this.r.a();
            a.a = gic.i0(j18);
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
            vw6 vw6Var2 = new vw6(a);
            this.r = vw6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - gic.T(vw6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                uk5 u = u(zk5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (is5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    wk5 wk5Var = (wk5) is5Var.get(gic.d(is5Var, Long.valueOf(j11), true));
                    uk5 u2 = u(wk5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = wk5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && zk5Var.f) {
                z5 = true;
            }
            vraVar = new vra(j2, j, j4, zk5Var.u, j15, j9, true, !z4, z5, qdfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !is5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((wk5) is5Var.get(gic.d(is5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = zk5Var.u;
            vraVar = new vra(j2, j, j19, j19, 0L, j3, true, false, true, qdfVar, i(), null);
        }
        n(vraVar);
    }
}
