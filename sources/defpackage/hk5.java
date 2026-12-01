package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class hk5 extends ch0 {
    public final oc3 i;
    public final m25 j;
    public final dk7 k;
    public final xs3 l;
    public final qcf m;
    public final boolean n;
    public final boolean o;
    public final sc3 p;
    public final long q;
    public dw6 r;
    public y7c s;
    public jw6 t;

    static {
        kw6.a("media3.exoplayer.hls");
    }

    public hk5(jw6 jw6Var, m25 m25Var, oc3 oc3Var, dk7 dk7Var, xs3 xs3Var, qcf qcfVar, sc3 sc3Var, long j, boolean z, int i) {
        this.t = jw6Var;
        this.r = jw6Var.c;
        this.j = m25Var;
        this.i = oc3Var;
        this.k = dk7Var;
        this.l = xs3Var;
        this.m = qcfVar;
        this.p = sc3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static bk5 u(pr5 pr5Var, long j) {
        bk5 bk5Var = null;
        for (int i = 0; i < pr5Var.size(); i++) {
            bk5 bk5Var2 = (bk5) pr5Var.get(i);
            if (bk5Var2.e > j) {
                break;
            }
            if (bk5Var2.x) {
                bk5Var = bk5Var2;
            }
        }
        return bk5Var;
    }

    @Override
    public final boolean a(jw6 jw6Var) {
        jw6 i = i();
        ew6 ew6Var = i.b;
        ew6Var.getClass();
        ew6 ew6Var2 = jw6Var.b;
        if (ew6Var2 != null && ew6Var2.a.equals(ew6Var.a) && ew6Var2.e.equals(ew6Var.e) && Objects.equals(ew6Var2.c, ew6Var.c) && i.c.equals(jw6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final cx6 c(z27 z27Var, v07 v07Var, long j) {
        jp b = b(z27Var);
        us3 us3Var = new us3(this.d.c, 0, z27Var);
        y7c y7cVar = this.s;
        wk8 wk8Var = this.g;
        wk8Var.getClass();
        return new xj5(this.i, this.p, this.j, y7cVar, this.l, us3Var, this.m, b, v07Var, this.k, this.n, this.o ? 1 : 0, wk8Var);
    }

    @Override
    public final synchronized jw6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        sc3 sc3Var = this.p;
        v07 v07Var = sc3Var.h;
        if (v07Var != null) {
            v07Var.g();
        }
        p28 p28Var = sc3Var.x;
        if (p28Var == null) {
            Uri uri = sc3Var.I;
            if (uri != null) {
                sc3Var.i(uri);
                return;
            }
            return;
        }
        throw p28Var;
    }

    @Override
    public final void m(y7c y7cVar) {
        boolean z;
        this.s = y7cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        wk8 wk8Var = this.g;
        wk8Var.getClass();
        xs3 xs3Var = this.l;
        xs3Var.w(myLooper, wk8Var);
        xs3Var.a();
        jp b = b(null);
        ew6 ew6Var = i().b;
        ew6Var.getClass();
        Uri uri = ew6Var.a;
        rb3 rb3Var = this.h;
        rb3Var.getClass();
        Handler q = jhc.q(null);
        sc3 sc3Var = this.p;
        sc3Var.n = q;
        sc3Var.f = b;
        sc3Var.r = this;
        sc3Var.s = rb3Var;
        Map map = Collections.EMPTY_MAP;
        x1f.l(uri, "The uri must be set.");
        r28 r28Var = new r28(((l83) sc3Var.a.a).createDataSource(), new t83(uri, 1, null, map, 0L, -1L, null, 1), 4, sc3Var.b.f());
        if (sc3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        x1f.p(z);
        v07 v07Var = new v07("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        sc3Var.h = v07Var;
        v07Var.x0(r28Var, sc3Var, sc3Var.c.v3(r28Var.c));
    }

    @Override
    public final void q() {
        sc3 sc3Var = this.p;
        HashMap hashMap = sc3Var.d;
        sc3Var.I = null;
        sc3Var.J = null;
        sc3Var.w = null;
        vj5 vj5Var = sc3Var.y;
        if (vj5Var != null) {
            vj5Var.f();
        }
        sc3Var.E = null;
        sc3Var.F = null;
        sc3Var.G = null;
        sc3Var.H = null;
        sc3Var.x = null;
        sc3Var.M = -9223372036854775807L;
        sc3Var.h.g0(null);
        sc3Var.h = null;
        for (rc3 rc3Var : hashMap.values()) {
            for (qc3 qc3Var : rc3Var.b.values()) {
                qc3Var.c.g0(null);
            }
        }
        sc3Var.n.removeCallbacksAndMessages(null);
        sc3Var.n = null;
        sc3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(jw6 jw6Var) {
        this.t = jw6Var;
    }

    public final void v(gk5 gk5Var) {
        long j;
        long j2;
        long j3;
        fra fraVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = gk5Var.p;
        boolean z3 = gk5Var.g;
        pr5 pr5Var = gk5Var.r;
        long j10 = gk5Var.u;
        long j11 = gk5Var.e;
        byte b = gk5Var.d;
        long j12 = gk5Var.h;
        if (z2) {
            j = jhc.i0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        sc3 sc3Var = this.p;
        sc3Var.w.getClass();
        qcf qcfVar = new qcf((byte) 20);
        if (sc3Var.L) {
            fk5 fk5Var = gk5Var.v;
            long j13 = fk5Var.c;
            long j14 = fk5Var.d;
            long j15 = j12 - sc3Var.M;
            boolean z4 = gk5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (gk5Var.p) {
                j5 = jhc.T(jhc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = jhc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && gk5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * gk5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = jhc.j(j7, j5, j17);
            dw6 dw6Var = i().c;
            boolean z5 = false;
            if (dw6Var.d == -3.4028235E38f && dw6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            cw6 a = this.r.a();
            a.a = jhc.i0(j18);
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
            dw6 dw6Var2 = new dw6(a);
            this.r = dw6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - jhc.T(dw6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                bk5 u = u(gk5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (pr5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    dk5 dk5Var = (dk5) pr5Var.get(jhc.d(pr5Var, Long.valueOf(j11), true));
                    bk5 u2 = u(dk5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = dk5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && gk5Var.f) {
                z5 = true;
            }
            fraVar = new fra(j2, j, j4, gk5Var.u, j15, j9, true, !z4, z5, qcfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !pr5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((dk5) pr5Var.get(jhc.d(pr5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = gk5Var.u;
            fraVar = new fra(j2, j, j19, j19, 0L, j3, true, false, true, qcfVar, i(), null);
        }
        n(fraVar);
    }
}
