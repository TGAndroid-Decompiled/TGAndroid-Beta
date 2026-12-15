package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class qn5 extends bi0 {
    public final ee3 i;
    public final yi9 j;
    public final in7 k;
    public final pu3 l;
    public final aif m;
    public final boolean n;
    public final boolean o;
    public final ie3 p;
    public final long q;
    public fz6 r;
    public ddc s;
    public lz6 t;

    static {
        mz6.a("media3.exoplayer.hls");
    }

    public qn5(lz6 lz6Var, yi9 yi9Var, ee3 ee3Var, in7 in7Var, pu3 pu3Var, aif aifVar, ie3 ie3Var, long j, boolean z, int i) {
        this.t = lz6Var;
        this.r = lz6Var.c;
        this.j = yi9Var;
        this.i = ee3Var;
        this.k = in7Var;
        this.l = pu3Var;
        this.m = aifVar;
        this.p = ie3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static kn5 u(zu5 zu5Var, long j) {
        kn5 kn5Var = null;
        for (int i = 0; i < zu5Var.size(); i++) {
            kn5 kn5Var2 = (kn5) zu5Var.get(i);
            if (kn5Var2.e > j) {
                break;
            }
            if (kn5Var2.x) {
                kn5Var = kn5Var2;
            }
        }
        return kn5Var;
    }

    @Override
    public final boolean a(lz6 lz6Var) {
        lz6 i = i();
        gz6 gz6Var = i.b;
        gz6Var.getClass();
        gz6 gz6Var2 = lz6Var.b;
        if (gz6Var2 != null && gz6Var2.a.equals(gz6Var.a) && gz6Var2.e.equals(gz6Var.e) && Objects.equals(gz6Var2.c, gz6Var.c) && i.c.equals(lz6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final d07 c(a67 a67Var, w37 w37Var, long j) {
        kq b = b(a67Var);
        mu3 mu3Var = new mu3(this.d.c, 0, a67Var);
        ddc ddcVar = this.s;
        dp8 dp8Var = this.g;
        dp8Var.getClass();
        return new gn5(this.i, this.p, this.j, ddcVar, this.l, mu3Var, this.m, b, w37Var, this.k, this.n, this.o ? 1 : 0, dp8Var);
    }

    @Override
    public final synchronized lz6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        ie3 ie3Var = this.p;
        w37 w37Var = ie3Var.h;
        if (w37Var != null) {
            w37Var.b();
        }
        w68 w68Var = ie3Var.x;
        if (w68Var == null) {
            Uri uri = ie3Var.I;
            if (uri != null) {
                ie3Var.j(uri);
                return;
            }
            return;
        }
        throw w68Var;
    }

    @Override
    public final void m(ddc ddcVar) {
        boolean z;
        this.s = ddcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        dp8 dp8Var = this.g;
        dp8Var.getClass();
        pu3 pu3Var = this.l;
        pu3Var.n(myLooper, dp8Var);
        pu3Var.a();
        kq b = b(null);
        gz6 gz6Var = i().b;
        gz6Var.getClass();
        Uri uri = gz6Var.a;
        gd3 gd3Var = this.h;
        gd3Var.getClass();
        Handler q = pmc.q(null);
        ie3 ie3Var = this.p;
        ie3Var.n = q;
        ie3Var.f = b;
        ie3Var.r = this;
        ie3Var.s = gd3Var;
        Map map = Collections.EMPTY_MAP;
        m7f.l(uri, "The uri must be set.");
        y68 y68Var = new y68(((aa3) ie3Var.a.a).createDataSource(), new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, ie3Var.b.c());
        if (ie3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        m7f.p(z);
        w37 w37Var = new w37("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ie3Var.h = w37Var;
        w37Var.s0(y68Var, ie3Var, ie3Var.c.v3(y68Var.c));
    }

    @Override
    public final void q() {
        ie3 ie3Var = this.p;
        HashMap hashMap = ie3Var.d;
        ie3Var.I = null;
        ie3Var.J = null;
        ie3Var.w = null;
        en5 en5Var = ie3Var.y;
        if (en5Var != null) {
            en5Var.f();
        }
        ie3Var.E = null;
        ie3Var.F = null;
        ie3Var.G = null;
        ie3Var.H = null;
        ie3Var.x = null;
        ie3Var.M = -9223372036854775807L;
        ie3Var.h.d0(null);
        ie3Var.h = null;
        for (he3 he3Var : hashMap.values()) {
            for (ge3 ge3Var : he3Var.b.values()) {
                ge3Var.c.d0(null);
            }
        }
        ie3Var.n.removeCallbacksAndMessages(null);
        ie3Var.n = null;
        ie3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(lz6 lz6Var) {
        this.t = lz6Var;
    }

    public final void v(pn5 pn5Var) {
        long j;
        long j2;
        long j3;
        yva yvaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = pn5Var.p;
        boolean z3 = pn5Var.g;
        zu5 zu5Var = pn5Var.r;
        long j10 = pn5Var.u;
        long j11 = pn5Var.e;
        byte b = pn5Var.d;
        long j12 = pn5Var.h;
        if (z2) {
            j = pmc.i0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        ie3 ie3Var = this.p;
        ie3Var.w.getClass();
        aif aifVar = new aif((byte) 20);
        if (ie3Var.L) {
            on5 on5Var = pn5Var.v;
            long j13 = on5Var.c;
            long j14 = on5Var.d;
            long j15 = j12 - ie3Var.M;
            boolean z4 = pn5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (pn5Var.p) {
                j5 = pmc.T(pmc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = pmc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && pn5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * pn5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = pmc.j(j7, j5, j17);
            fz6 fz6Var = i().c;
            boolean z5 = false;
            if (fz6Var.d == -3.4028235E38f && fz6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            ez6 a = this.r.a();
            a.a = pmc.i0(j18);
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
            fz6 fz6Var2 = new fz6(a);
            this.r = fz6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - pmc.T(fz6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                kn5 u = u(pn5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (zu5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    mn5 mn5Var = (mn5) zu5Var.get(pmc.d(zu5Var, Long.valueOf(j11), true));
                    kn5 u2 = u(mn5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = mn5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && pn5Var.f) {
                z5 = true;
            }
            yvaVar = new yva(j2, j, j4, pn5Var.u, j15, j9, true, !z4, z5, aifVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !zu5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((mn5) zu5Var.get(pmc.d(zu5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = pn5Var.u;
            yvaVar = new yva(j2, j, j19, j19, 0L, j3, true, false, true, aifVar, i(), null);
        }
        n(yvaVar);
    }
}
