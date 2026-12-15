package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class pn5 extends bi0 {
    public final ee3 i;
    public final xi9 j;
    public final hn7 k;
    public final ou3 l;
    public final yhf m;
    public final boolean n;
    public final boolean o;
    public final ie3 p;
    public final long q;
    public ez6 r;
    public bdc s;
    public kz6 t;

    static {
        lz6.a("media3.exoplayer.hls");
    }

    public pn5(kz6 kz6Var, xi9 xi9Var, ee3 ee3Var, hn7 hn7Var, ou3 ou3Var, yhf yhfVar, ie3 ie3Var, long j, boolean z, int i) {
        this.t = kz6Var;
        this.r = kz6Var.c;
        this.j = xi9Var;
        this.i = ee3Var;
        this.k = hn7Var;
        this.l = ou3Var;
        this.m = yhfVar;
        this.p = ie3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static jn5 u(yu5 yu5Var, long j) {
        jn5 jn5Var = null;
        for (int i = 0; i < yu5Var.size(); i++) {
            jn5 jn5Var2 = (jn5) yu5Var.get(i);
            if (jn5Var2.e > j) {
                break;
            }
            if (jn5Var2.x) {
                jn5Var = jn5Var2;
            }
        }
        return jn5Var;
    }

    @Override
    public final boolean a(kz6 kz6Var) {
        kz6 i = i();
        fz6 fz6Var = i.b;
        fz6Var.getClass();
        fz6 fz6Var2 = kz6Var.b;
        if (fz6Var2 != null && fz6Var2.a.equals(fz6Var.a) && fz6Var2.e.equals(fz6Var.e) && Objects.equals(fz6Var2.c, fz6Var.c) && i.c.equals(kz6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final c07 c(z57 z57Var, v37 v37Var, long j) {
        kq b = b(z57Var);
        lu3 lu3Var = new lu3(this.d.c, 0, z57Var);
        bdc bdcVar = this.s;
        cp8 cp8Var = this.g;
        cp8Var.getClass();
        return new fn5(this.i, this.p, this.j, bdcVar, this.l, lu3Var, this.m, b, v37Var, this.k, this.n, this.o ? 1 : 0, cp8Var);
    }

    @Override
    public final synchronized kz6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        ie3 ie3Var = this.p;
        v37 v37Var = ie3Var.h;
        if (v37Var != null) {
            v37Var.b();
        }
        v68 v68Var = ie3Var.x;
        if (v68Var == null) {
            Uri uri = ie3Var.I;
            if (uri != null) {
                ie3Var.j(uri);
                return;
            }
            return;
        }
        throw v68Var;
    }

    @Override
    public final void m(bdc bdcVar) {
        boolean z;
        this.s = bdcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        cp8 cp8Var = this.g;
        cp8Var.getClass();
        ou3 ou3Var = this.l;
        ou3Var.n(myLooper, cp8Var);
        ou3Var.a();
        kq b = b(null);
        fz6 fz6Var = i().b;
        fz6Var.getClass();
        Uri uri = fz6Var.a;
        gd3 gd3Var = this.h;
        gd3Var.getClass();
        Handler q = nmc.q(null);
        ie3 ie3Var = this.p;
        ie3Var.n = q;
        ie3Var.f = b;
        ie3Var.r = this;
        ie3Var.s = gd3Var;
        Map map = Collections.EMPTY_MAP;
        k7f.l(uri, "The uri must be set.");
        x68 x68Var = new x68(((aa3) ie3Var.a.a).createDataSource(), new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, ie3Var.b.c());
        if (ie3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        k7f.p(z);
        v37 v37Var = new v37("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ie3Var.h = v37Var;
        v37Var.s0(x68Var, ie3Var, ie3Var.c.v3(x68Var.c));
    }

    @Override
    public final void q() {
        ie3 ie3Var = this.p;
        HashMap hashMap = ie3Var.d;
        ie3Var.I = null;
        ie3Var.J = null;
        ie3Var.w = null;
        dn5 dn5Var = ie3Var.y;
        if (dn5Var != null) {
            dn5Var.f();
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
    public final synchronized void t(kz6 kz6Var) {
        this.t = kz6Var;
    }

    public final void v(on5 on5Var) {
        long j;
        long j2;
        long j3;
        xva xvaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = on5Var.p;
        boolean z3 = on5Var.g;
        yu5 yu5Var = on5Var.r;
        long j10 = on5Var.u;
        long j11 = on5Var.e;
        byte b = on5Var.d;
        long j12 = on5Var.h;
        if (z2) {
            j = nmc.i0(j12);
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
        yhf yhfVar = new yhf((byte) 20);
        if (ie3Var.L) {
            nn5 nn5Var = on5Var.v;
            long j13 = nn5Var.c;
            long j14 = nn5Var.d;
            long j15 = j12 - ie3Var.M;
            boolean z4 = on5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (on5Var.p) {
                j5 = nmc.T(nmc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = nmc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && on5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * on5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = nmc.j(j7, j5, j17);
            ez6 ez6Var = i().c;
            boolean z5 = false;
            if (ez6Var.d == -3.4028235E38f && ez6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            dz6 a = this.r.a();
            a.a = nmc.i0(j18);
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
            ez6 ez6Var2 = new ez6(a);
            this.r = ez6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - nmc.T(ez6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                jn5 u = u(on5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (yu5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    ln5 ln5Var = (ln5) yu5Var.get(nmc.d(yu5Var, Long.valueOf(j11), true));
                    jn5 u2 = u(ln5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = ln5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && on5Var.f) {
                z5 = true;
            }
            xvaVar = new xva(j2, j, j4, on5Var.u, j15, j9, true, !z4, z5, yhfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !yu5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((ln5) yu5Var.get(nmc.d(yu5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = on5Var.u;
            xvaVar = new xva(j2, j, j19, j19, 0L, j3, true, false, true, yhfVar, i(), null);
        }
        n(xvaVar);
    }
}
