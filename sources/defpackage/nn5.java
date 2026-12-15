package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class nn5 extends bi0 {
    public final ee3 i;
    public final ui9 j;
    public final en7 k;
    public final mu3 l;
    public final ohf m;
    public final boolean n;
    public final boolean o;
    public final ie3 p;
    public final long q;
    public bz6 r;
    public ucc s;
    public hz6 t;

    static {
        iz6.a("media3.exoplayer.hls");
    }

    public nn5(hz6 hz6Var, ui9 ui9Var, ee3 ee3Var, en7 en7Var, mu3 mu3Var, ohf ohfVar, ie3 ie3Var, long j, boolean z, int i) {
        this.t = hz6Var;
        this.r = hz6Var.c;
        this.j = ui9Var;
        this.i = ee3Var;
        this.k = en7Var;
        this.l = mu3Var;
        this.m = ohfVar;
        this.p = ie3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static hn5 u(wu5 wu5Var, long j) {
        hn5 hn5Var = null;
        for (int i = 0; i < wu5Var.size(); i++) {
            hn5 hn5Var2 = (hn5) wu5Var.get(i);
            if (hn5Var2.e > j) {
                break;
            }
            if (hn5Var2.x) {
                hn5Var = hn5Var2;
            }
        }
        return hn5Var;
    }

    @Override
    public final boolean a(hz6 hz6Var) {
        hz6 i = i();
        cz6 cz6Var = i.b;
        cz6Var.getClass();
        cz6 cz6Var2 = hz6Var.b;
        if (cz6Var2 != null && cz6Var2.a.equals(cz6Var.a) && cz6Var2.e.equals(cz6Var.e) && Objects.equals(cz6Var2.c, cz6Var.c) && i.c.equals(hz6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final zz6 c(w57 w57Var, s37 s37Var, long j) {
        kq b = b(w57Var);
        ju3 ju3Var = new ju3(this.d.c, 0, w57Var);
        ucc uccVar = this.s;
        zo8 zo8Var = this.g;
        zo8Var.getClass();
        return new dn5(this.i, this.p, this.j, uccVar, this.l, ju3Var, this.m, b, s37Var, this.k, this.n, this.o ? 1 : 0, zo8Var);
    }

    @Override
    public final synchronized hz6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        ie3 ie3Var = this.p;
        s37 s37Var = ie3Var.h;
        if (s37Var != null) {
            s37Var.b();
        }
        s68 s68Var = ie3Var.x;
        if (s68Var == null) {
            Uri uri = ie3Var.I;
            if (uri != null) {
                ie3Var.j(uri);
                return;
            }
            return;
        }
        throw s68Var;
    }

    @Override
    public final void m(ucc uccVar) {
        boolean z;
        this.s = uccVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        zo8 zo8Var = this.g;
        zo8Var.getClass();
        mu3 mu3Var = this.l;
        mu3Var.n(myLooper, zo8Var);
        mu3Var.a();
        kq b = b(null);
        cz6 cz6Var = i().b;
        cz6Var.getClass();
        Uri uri = cz6Var.a;
        gd3 gd3Var = this.h;
        gd3Var.getClass();
        Handler q = gmc.q(null);
        ie3 ie3Var = this.p;
        ie3Var.n = q;
        ie3Var.f = b;
        ie3Var.r = this;
        ie3Var.s = gd3Var;
        Map map = Collections.EMPTY_MAP;
        a7f.l(uri, "The uri must be set.");
        u68 u68Var = new u68(((aa3) ie3Var.a.a).createDataSource(), new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, ie3Var.b.c());
        if (ie3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        a7f.p(z);
        s37 s37Var = new s37("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ie3Var.h = s37Var;
        s37Var.s0(u68Var, ie3Var, ie3Var.c.v3(u68Var.c));
    }

    @Override
    public final void q() {
        ie3 ie3Var = this.p;
        HashMap hashMap = ie3Var.d;
        ie3Var.I = null;
        ie3Var.J = null;
        ie3Var.w = null;
        bn5 bn5Var = ie3Var.y;
        if (bn5Var != null) {
            bn5Var.f();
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
    public final synchronized void t(hz6 hz6Var) {
        this.t = hz6Var;
    }

    public final void v(mn5 mn5Var) {
        long j;
        long j2;
        long j3;
        uva uvaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = mn5Var.p;
        boolean z3 = mn5Var.g;
        wu5 wu5Var = mn5Var.r;
        long j10 = mn5Var.u;
        long j11 = mn5Var.e;
        byte b = mn5Var.d;
        long j12 = mn5Var.h;
        if (z2) {
            j = gmc.i0(j12);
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
        ohf ohfVar = new ohf((byte) 20);
        if (ie3Var.L) {
            ln5 ln5Var = mn5Var.v;
            long j13 = ln5Var.c;
            long j14 = ln5Var.d;
            long j15 = j12 - ie3Var.M;
            boolean z4 = mn5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (mn5Var.p) {
                j5 = gmc.T(gmc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = gmc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && mn5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * mn5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = gmc.j(j7, j5, j17);
            bz6 bz6Var = i().c;
            boolean z5 = false;
            if (bz6Var.d == -3.4028235E38f && bz6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            az6 a = this.r.a();
            a.a = gmc.i0(j18);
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
            bz6 bz6Var2 = new bz6(a);
            this.r = bz6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - gmc.T(bz6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                hn5 u = u(mn5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (wu5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    jn5 jn5Var = (jn5) wu5Var.get(gmc.d(wu5Var, Long.valueOf(j11), true));
                    hn5 u2 = u(jn5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = jn5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && mn5Var.f) {
                z5 = true;
            }
            uvaVar = new uva(j2, j, j4, mn5Var.u, j15, j9, true, !z4, z5, ohfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !wu5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((jn5) wu5Var.get(gmc.d(wu5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = mn5Var.u;
            uvaVar = new uva(j2, j, j19, j19, 0L, j3, true, false, true, ohfVar, i(), null);
        }
        n(uvaVar);
    }
}
