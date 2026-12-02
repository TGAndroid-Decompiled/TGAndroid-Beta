package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class bl5 extends ph0 {
    public final hd3 i;
    public final uu2 j;
    public final xk7 k;
    public final qt3 l;
    public final rdf m;
    public final boolean n;
    public final boolean o;
    public final ld3 p;
    public final long q;
    public ww6 r;
    public t8c s;
    public cx6 t;

    static {
        dx6.a("media3.exoplayer.hls");
    }

    public bl5(cx6 cx6Var, uu2 uu2Var, hd3 hd3Var, xk7 xk7Var, qt3 qt3Var, rdf rdfVar, ld3 ld3Var, long j, boolean z, int i) {
        this.t = cx6Var;
        this.r = cx6Var.c;
        this.j = uu2Var;
        this.i = hd3Var;
        this.k = xk7Var;
        this.l = qt3Var;
        this.m = rdfVar;
        this.p = ld3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static vk5 u(js5 js5Var, long j) {
        vk5 vk5Var = null;
        for (int i = 0; i < js5Var.size(); i++) {
            vk5 vk5Var2 = (vk5) js5Var.get(i);
            if (vk5Var2.e > j) {
                break;
            }
            if (vk5Var2.x) {
                vk5Var = vk5Var2;
            }
        }
        return vk5Var;
    }

    @Override
    public final boolean a(cx6 cx6Var) {
        cx6 i = i();
        xw6 xw6Var = i.b;
        xw6Var.getClass();
        xw6 xw6Var2 = cx6Var.b;
        if (xw6Var2 != null && xw6Var2.a.equals(xw6Var.a) && xw6Var2.e.equals(xw6Var.e) && Objects.equals(xw6Var2.c, xw6Var.c) && i.c.equals(cx6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final ux6 c(s37 s37Var, o17 o17Var, long j) {
        wp b = b(s37Var);
        nt3 nt3Var = new nt3(this.d.c, 0, s37Var);
        t8c t8cVar = this.s;
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        return new rk5(this.i, this.p, this.j, t8cVar, this.l, nt3Var, this.m, b, o17Var, this.k, this.n, this.o ? 1 : 0, ol8Var);
    }

    @Override
    public final synchronized cx6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        ld3 ld3Var = this.p;
        o17 o17Var = ld3Var.h;
        if (o17Var != null) {
            o17Var.g();
        }
        g38 g38Var = ld3Var.x;
        if (g38Var == null) {
            Uri uri = ld3Var.I;
            if (uri != null) {
                ld3Var.i(uri);
                return;
            }
            return;
        }
        throw g38Var;
    }

    @Override
    public final void m(t8c t8cVar) {
        boolean z;
        this.s = t8cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        qt3 qt3Var = this.l;
        qt3Var.s(myLooper, ol8Var);
        qt3Var.a();
        wp b = b(null);
        xw6 xw6Var = i().b;
        xw6Var.getClass();
        Uri uri = xw6Var.a;
        kc3 kc3Var = this.h;
        kc3Var.getClass();
        Handler q = hic.q(null);
        ld3 ld3Var = this.p;
        ld3Var.n = q;
        ld3Var.f = b;
        ld3Var.r = this;
        ld3Var.s = kc3Var;
        Map map = Collections.EMPTY_MAP;
        w2f.l(uri, "The uri must be set.");
        i38 i38Var = new i38(((e93) ld3Var.a.a).createDataSource(), new m93(uri, 1, null, map, 0L, -1L, null, 1), 4, ld3Var.b.q());
        if (ld3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        o17 o17Var = new o17("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ld3Var.h = o17Var;
        o17Var.y0(i38Var, ld3Var, ld3Var.c.v3(i38Var.c));
    }

    @Override
    public final void q() {
        ld3 ld3Var = this.p;
        HashMap hashMap = ld3Var.d;
        ld3Var.I = null;
        ld3Var.J = null;
        ld3Var.w = null;
        pk5 pk5Var = ld3Var.y;
        if (pk5Var != null) {
            pk5Var.f();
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
    public final synchronized void t(cx6 cx6Var) {
        this.t = cx6Var;
    }

    public final void v(al5 al5Var) {
        long j;
        long j2;
        long j3;
        wra wraVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = al5Var.p;
        boolean z3 = al5Var.g;
        js5 js5Var = al5Var.r;
        long j10 = al5Var.u;
        long j11 = al5Var.e;
        byte b = al5Var.d;
        long j12 = al5Var.h;
        if (z2) {
            j = hic.i0(j12);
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
        rdf rdfVar = new rdf((byte) 20);
        if (ld3Var.L) {
            zk5 zk5Var = al5Var.v;
            long j13 = zk5Var.c;
            long j14 = zk5Var.d;
            long j15 = j12 - ld3Var.M;
            boolean z4 = al5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (al5Var.p) {
                j5 = hic.T(hic.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = hic.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && al5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * al5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = hic.j(j7, j5, j17);
            ww6 ww6Var = i().c;
            boolean z5 = false;
            if (ww6Var.d == -3.4028235E38f && ww6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            vw6 a = this.r.a();
            a.a = hic.i0(j18);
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
            ww6 ww6Var2 = new ww6(a);
            this.r = ww6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - hic.T(ww6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                vk5 u = u(al5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (js5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    xk5 xk5Var = (xk5) js5Var.get(hic.d(js5Var, Long.valueOf(j11), true));
                    vk5 u2 = u(xk5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = xk5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && al5Var.f) {
                z5 = true;
            }
            wraVar = new wra(j2, j, j4, al5Var.u, j15, j9, true, !z4, z5, rdfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !js5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((xk5) js5Var.get(hic.d(js5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = al5Var.u;
            wraVar = new wra(j2, j, j19, j19, 0L, j3, true, false, true, rdfVar, i(), null);
        }
        n(wraVar);
    }
}
