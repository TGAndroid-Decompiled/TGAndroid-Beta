package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class aj5 extends sh0 {
    public final qc3 i;
    public final jcd j;
    public final vi7 k;
    public final xs3 l;
    public final iaf m;
    public final boolean n;
    public final boolean o;
    public final uc3 p;
    public final long q;
    public xu6 r;
    public w5c s;
    public dv6 t;

    static {
        ev6.a("media3.exoplayer.hls");
    }

    public aj5(dv6 dv6Var, jcd jcdVar, qc3 qc3Var, vi7 vi7Var, xs3 xs3Var, iaf iafVar, uc3 uc3Var, long j, boolean z, int i) {
        this.t = dv6Var;
        this.r = dv6Var.c;
        this.j = jcdVar;
        this.i = qc3Var;
        this.k = vi7Var;
        this.l = xs3Var;
        this.m = iafVar;
        this.p = uc3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static ui5 u(kq5 kq5Var, long j) {
        ui5 ui5Var = null;
        for (int i = 0; i < kq5Var.size(); i++) {
            ui5 ui5Var2 = (ui5) kq5Var.get(i);
            if (ui5Var2.e > j) {
                break;
            }
            if (ui5Var2.x) {
                ui5Var = ui5Var2;
            }
        }
        return ui5Var;
    }

    @Override
    public final boolean a(dv6 dv6Var) {
        dv6 i = i();
        yu6 yu6Var = i.b;
        yu6Var.getClass();
        yu6 yu6Var2 = dv6Var.b;
        if (yu6Var2 != null && yu6Var2.a.equals(yu6Var.a) && yu6Var2.e.equals(yu6Var.e) && Objects.equals(yu6Var2.c, yu6Var.c) && i.c.equals(dv6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final vv6 c(s17 s17Var, oz6 oz6Var, long j) {
        kq b = b(s17Var);
        us3 us3Var = new us3(this.d.c, 0, s17Var);
        w5c w5cVar = this.s;
        ti8 ti8Var = this.g;
        ti8Var.getClass();
        return new qi5(this.i, this.p, this.j, w5cVar, this.l, us3Var, this.m, b, oz6Var, this.k, this.n, this.o ? 1 : 0, ti8Var);
    }

    @Override
    public final synchronized dv6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        uc3 uc3Var = this.p;
        oz6 oz6Var = uc3Var.h;
        if (oz6Var != null) {
            oz6Var.g();
        }
        q08 q08Var = uc3Var.x;
        if (q08Var == null) {
            Uri uri = uc3Var.I;
            if (uri != null) {
                uc3Var.i(uri);
                return;
            }
            return;
        }
        throw q08Var;
    }

    @Override
    public final void m(w5c w5cVar) {
        boolean z;
        this.s = w5cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ti8 ti8Var = this.g;
        ti8Var.getClass();
        xs3 xs3Var = this.l;
        xs3Var.w(myLooper, ti8Var);
        xs3Var.a();
        kq b = b(null);
        yu6 yu6Var = i().b;
        yu6Var.getClass();
        Uri uri = yu6Var.a;
        tb3 tb3Var = this.h;
        tb3Var.getClass();
        Handler q = ifc.q(null);
        uc3 uc3Var = this.p;
        uc3Var.n = q;
        uc3Var.f = b;
        uc3Var.r = this;
        uc3Var.s = tb3Var;
        Map map = Collections.EMPTY_MAP;
        kze.l(uri, "The uri must be set.");
        s08 s08Var = new s08(((n83) uc3Var.a.b).createDataSource(), new v83(uri, 1, null, map, 0L, -1L, null, 1), 4, uc3Var.b.v());
        if (uc3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z);
        oz6 oz6Var = new oz6("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        uc3Var.h = oz6Var;
        oz6Var.t0(s08Var, uc3Var, uc3Var.c.v3(s08Var.c));
    }

    @Override
    public final void q() {
        uc3 uc3Var = this.p;
        HashMap hashMap = uc3Var.d;
        uc3Var.I = null;
        uc3Var.J = null;
        uc3Var.w = null;
        oi5 oi5Var = uc3Var.y;
        if (oi5Var != null) {
            oi5Var.f();
        }
        uc3Var.E = null;
        uc3Var.F = null;
        uc3Var.G = null;
        uc3Var.H = null;
        uc3Var.x = null;
        uc3Var.M = -9223372036854775807L;
        uc3Var.h.c0(null);
        uc3Var.h = null;
        for (tc3 tc3Var : hashMap.values()) {
            for (sc3 sc3Var : tc3Var.b.values()) {
                sc3Var.c.c0(null);
            }
        }
        uc3Var.n.removeCallbacksAndMessages(null);
        uc3Var.n = null;
        uc3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(dv6 dv6Var) {
        this.t = dv6Var;
    }

    public final void v(zi5 zi5Var) {
        long j;
        long j2;
        long j3;
        apa apaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = zi5Var.p;
        boolean z3 = zi5Var.g;
        kq5 kq5Var = zi5Var.r;
        long j10 = zi5Var.u;
        long j11 = zi5Var.e;
        byte b = zi5Var.d;
        long j12 = zi5Var.h;
        if (z2) {
            j = ifc.i0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        uc3 uc3Var = this.p;
        uc3Var.w.getClass();
        iaf iafVar = new iaf((byte) 20);
        if (uc3Var.L) {
            yi5 yi5Var = zi5Var.v;
            long j13 = yi5Var.c;
            long j14 = yi5Var.d;
            long j15 = j12 - uc3Var.M;
            boolean z4 = zi5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (zi5Var.p) {
                j5 = ifc.T(ifc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = ifc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && zi5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * zi5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = ifc.j(j7, j5, j17);
            xu6 xu6Var = i().c;
            boolean z5 = false;
            if (xu6Var.d == -3.4028235E38f && xu6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            wu6 a = this.r.a();
            a.a = ifc.i0(j18);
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
            xu6 xu6Var2 = new xu6(a);
            this.r = xu6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - ifc.T(xu6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                ui5 u = u(zi5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (kq5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    wi5 wi5Var = (wi5) kq5Var.get(ifc.d(kq5Var, Long.valueOf(j11), true));
                    ui5 u2 = u(wi5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = wi5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && zi5Var.f) {
                z5 = true;
            }
            apaVar = new apa(j2, j, j4, zi5Var.u, j15, j9, true, !z4, z5, iafVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !kq5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((wi5) kq5Var.get(ifc.d(kq5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = zi5Var.u;
            apaVar = new apa(j2, j, j19, j19, 0L, j3, true, false, true, iafVar, i(), null);
        }
        n(apaVar);
    }
}
