package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class cl5 extends qh0 {
    public final id3 i;
    public final vu2 j;
    public final xk7 k;
    public final rt3 l;
    public final qdf m;
    public final boolean n;
    public final boolean o;
    public final md3 p;
    public final long q;
    public xw6 r;
    public t8c s;
    public dx6 t;

    static {
        ex6.a("media3.exoplayer.hls");
    }

    public cl5(dx6 dx6Var, vu2 vu2Var, id3 id3Var, xk7 xk7Var, rt3 rt3Var, qdf qdfVar, md3 md3Var, long j, boolean z, int i) {
        this.t = dx6Var;
        this.r = dx6Var.c;
        this.j = vu2Var;
        this.i = id3Var;
        this.k = xk7Var;
        this.l = rt3Var;
        this.m = qdfVar;
        this.p = md3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static wk5 u(ks5 ks5Var, long j) {
        wk5 wk5Var = null;
        for (int i = 0; i < ks5Var.size(); i++) {
            wk5 wk5Var2 = (wk5) ks5Var.get(i);
            if (wk5Var2.e > j) {
                break;
            }
            if (wk5Var2.x) {
                wk5Var = wk5Var2;
            }
        }
        return wk5Var;
    }

    @Override
    public final boolean a(dx6 dx6Var) {
        dx6 i = i();
        yw6 yw6Var = i.b;
        yw6Var.getClass();
        yw6 yw6Var2 = dx6Var.b;
        if (yw6Var2 != null && yw6Var2.a.equals(yw6Var.a) && yw6Var2.e.equals(yw6Var.e) && Objects.equals(yw6Var2.c, yw6Var.c) && i.c.equals(dx6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final vx6 c(t37 t37Var, p17 p17Var, long j) {
        xp b = b(t37Var);
        ot3 ot3Var = new ot3(this.d.c, 0, t37Var);
        t8c t8cVar = this.s;
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        return new sk5(this.i, this.p, this.j, t8cVar, this.l, ot3Var, this.m, b, p17Var, this.k, this.n, this.o ? 1 : 0, ol8Var);
    }

    @Override
    public final synchronized dx6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        md3 md3Var = this.p;
        p17 p17Var = md3Var.h;
        if (p17Var != null) {
            p17Var.g();
        }
        g38 g38Var = md3Var.x;
        if (g38Var == null) {
            Uri uri = md3Var.I;
            if (uri != null) {
                md3Var.i(uri);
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
        rt3 rt3Var = this.l;
        rt3Var.s(myLooper, ol8Var);
        rt3Var.a();
        xp b = b(null);
        yw6 yw6Var = i().b;
        yw6Var.getClass();
        Uri uri = yw6Var.a;
        lc3 lc3Var = this.h;
        lc3Var.getClass();
        Handler q = hic.q(null);
        md3 md3Var = this.p;
        md3Var.n = q;
        md3Var.f = b;
        md3Var.r = this;
        md3Var.s = lc3Var;
        Map map = Collections.EMPTY_MAP;
        v2f.l(uri, "The uri must be set.");
        i38 i38Var = new i38(((f93) md3Var.a.a).createDataSource(), new n93(uri, 1, null, map, 0L, -1L, null, 1), 4, md3Var.b.q());
        if (md3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        p17 p17Var = new p17("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        md3Var.h = p17Var;
        p17Var.y0(i38Var, md3Var, md3Var.c.v3(i38Var.c));
    }

    @Override
    public final void q() {
        md3 md3Var = this.p;
        HashMap hashMap = md3Var.d;
        md3Var.I = null;
        md3Var.J = null;
        md3Var.w = null;
        qk5 qk5Var = md3Var.y;
        if (qk5Var != null) {
            qk5Var.f();
        }
        md3Var.E = null;
        md3Var.F = null;
        md3Var.G = null;
        md3Var.H = null;
        md3Var.x = null;
        md3Var.M = -9223372036854775807L;
        md3Var.h.h0(null);
        md3Var.h = null;
        for (ld3 ld3Var : hashMap.values()) {
            for (kd3 kd3Var : ld3Var.b.values()) {
                kd3Var.c.h0(null);
            }
        }
        md3Var.n.removeCallbacksAndMessages(null);
        md3Var.n = null;
        md3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(dx6 dx6Var) {
        this.t = dx6Var;
    }

    public final void v(bl5 bl5Var) {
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
        boolean z2 = bl5Var.p;
        boolean z3 = bl5Var.g;
        ks5 ks5Var = bl5Var.r;
        long j10 = bl5Var.u;
        long j11 = bl5Var.e;
        byte b = bl5Var.d;
        long j12 = bl5Var.h;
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
        md3 md3Var = this.p;
        md3Var.w.getClass();
        qdf qdfVar = new qdf((byte) 20);
        if (md3Var.L) {
            al5 al5Var = bl5Var.v;
            long j13 = al5Var.c;
            long j14 = al5Var.d;
            long j15 = j12 - md3Var.M;
            boolean z4 = bl5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (bl5Var.p) {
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
                } else if (j14 != -9223372036854775807L && bl5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * bl5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = hic.j(j7, j5, j17);
            xw6 xw6Var = i().c;
            boolean z5 = false;
            if (xw6Var.d == -3.4028235E38f && xw6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            ww6 a = this.r.a();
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
            xw6 xw6Var2 = new xw6(a);
            this.r = xw6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - hic.T(xw6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                wk5 u = u(bl5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (ks5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    yk5 yk5Var = (yk5) ks5Var.get(hic.d(ks5Var, Long.valueOf(j11), true));
                    wk5 u2 = u(yk5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = yk5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && bl5Var.f) {
                z5 = true;
            }
            wraVar = new wra(j2, j, j4, bl5Var.u, j15, j9, true, !z4, z5, qdfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !ks5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((yk5) ks5Var.get(hic.d(ks5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = bl5Var.u;
            wraVar = new wra(j2, j, j19, j19, 0L, j3, true, false, true, qdfVar, i(), null);
        }
        n(wraVar);
    }
}
