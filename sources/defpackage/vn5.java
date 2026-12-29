package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class vn5 extends ri0 {
    public final ae3 i;
    public final zd3 j;
    public final lo7 k;
    public final fv3 l;
    public final d8i m;
    public final boolean n;
    public final boolean o;
    public final fe3 p;
    public final long q;
    public o07 r;
    public b1f s;
    public u07 t;

    static {
        v07.a("media3.exoplayer.hls");
    }

    public vn5(u07 u07Var, zd3 zd3Var, ae3 ae3Var, lo7 lo7Var, fv3 fv3Var, d8i d8iVar, fe3 fe3Var, long j, boolean z, int i) {
        this.t = u07Var;
        this.r = u07Var.c;
        this.j = zd3Var;
        this.i = ae3Var;
        this.k = lo7Var;
        this.l = fv3Var;
        this.m = d8iVar;
        this.p = fe3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static pn5 u(fv5 fv5Var, long j) {
        pn5 pn5Var = null;
        for (int i = 0; i < fv5Var.size(); i++) {
            pn5 pn5Var2 = (pn5) fv5Var.get(i);
            if (pn5Var2.e > j) {
                break;
            }
            if (pn5Var2.x) {
                pn5Var = pn5Var2;
            }
        }
        return pn5Var;
    }

    @Override
    public final boolean a(u07 u07Var) {
        u07 i = i();
        p07 p07Var = i.b;
        p07Var.getClass();
        p07 p07Var2 = u07Var.b;
        if (p07Var2 != null && p07Var2.a.equals(p07Var.a) && p07Var2.e.equals(p07Var.e) && Objects.equals(p07Var2.c, p07Var.c) && i.c.equals(u07Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final m17 c(h77 h77Var, cl2 cl2Var, long j) {
        wq b = b(h77Var);
        cv3 cv3Var = new cv3(this.d.c, 0, h77Var);
        b1f b1fVar = this.s;
        mq8 mq8Var = this.g;
        mq8Var.getClass();
        return new ln5(this.i, this.p, this.j, b1fVar, this.l, cv3Var, this.m, b, cl2Var, this.k, this.n, this.o ? 1 : 0, mq8Var);
    }

    @Override
    public final synchronized u07 i() {
        return this.t;
    }

    @Override
    public final void k() {
        fe3 fe3Var = this.p;
        d57 d57Var = fe3Var.h;
        if (d57Var != null) {
            d57Var.e();
        }
        u88 u88Var = fe3Var.x;
        if (u88Var == null) {
            Uri uri = fe3Var.L;
            if (uri != null) {
                fe3Var.j(uri);
                return;
            }
            return;
        }
        throw u88Var;
    }

    @Override
    public final void m(b1f b1fVar) {
        boolean z;
        this.s = b1fVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        mq8 mq8Var = this.g;
        mq8Var.getClass();
        fv3 fv3Var = this.l;
        fv3Var.o(myLooper, mq8Var);
        fv3Var.a();
        wq b = b(null);
        p07 p07Var = i().b;
        p07Var.getClass();
        Uri uri = p07Var.a;
        uc3 uc3Var = this.h;
        uc3Var.getClass();
        Handler r = lbf.r(null);
        fe3 fe3Var = this.p;
        fe3Var.n = r;
        fe3Var.f = b;
        fe3Var.r = this;
        fe3Var.s = uc3Var;
        Map map = Collections.EMPTY_MAP;
        wyh.l(uri, "The uri must be set.");
        w88 w88Var = new w88(((g93) fe3Var.a.b).createDataSource(), new o93(uri, 1, null, map, 0L, -1L, null, 1), 4, fe3Var.b.c());
        if (fe3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        d57 d57Var = new d57("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        fe3Var.h = d57Var;
        d57Var.q0(w88Var, fe3Var, fe3Var.c.f(w88Var.c));
    }

    @Override
    public final void q() {
        fe3 fe3Var = this.p;
        HashMap hashMap = fe3Var.d;
        fe3Var.L = null;
        fe3Var.M = null;
        fe3Var.w = null;
        jn5 jn5Var = fe3Var.y;
        if (jn5Var != null) {
            jn5Var.f();
        }
        fe3Var.H = null;
        fe3Var.I = null;
        fe3Var.J = null;
        fe3Var.K = null;
        fe3Var.x = null;
        fe3Var.P = -9223372036854775807L;
        fe3Var.h.Y(null);
        fe3Var.h = null;
        for (ee3 ee3Var : hashMap.values()) {
            for (de3 de3Var : ee3Var.b.values()) {
                de3Var.c.Y(null);
            }
        }
        fe3Var.n.removeCallbacksAndMessages(null);
        fe3Var.n = null;
        fe3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(u07 u07Var) {
        this.t = u07Var;
    }

    public final void v(un5 un5Var) {
        long j;
        long j2;
        long j3;
        ewa ewaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = un5Var.p;
        boolean z3 = un5Var.g;
        fv5 fv5Var = un5Var.r;
        long j10 = un5Var.u;
        long j11 = un5Var.e;
        byte b = un5Var.d;
        long j12 = un5Var.h;
        if (z2) {
            j = lbf.n0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        fe3 fe3Var = this.p;
        fe3Var.w.getClass();
        yji yjiVar = new yji((byte) 21);
        if (fe3Var.O) {
            tn5 tn5Var = un5Var.v;
            long j13 = tn5Var.c;
            long j14 = tn5Var.d;
            long j15 = j12 - fe3Var.P;
            boolean z4 = un5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (un5Var.p) {
                j5 = lbf.X(lbf.G(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = lbf.X(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && un5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * un5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long k = lbf.k(j7, j5, j17);
            o07 o07Var = i().c;
            boolean z5 = false;
            if (o07Var.d == -3.4028235E38f && o07Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            n07 a = this.r.a();
            a.a = lbf.n0(k);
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
            o07 o07Var2 = new o07(a);
            this.r = o07Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - lbf.X(o07Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                pn5 u = u(un5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (fv5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    rn5 rn5Var = (rn5) fv5Var.get(lbf.d(fv5Var, Long.valueOf(j11), true));
                    pn5 u2 = u(rn5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = rn5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && un5Var.f) {
                z5 = true;
            }
            ewaVar = new ewa(j2, j, j4, un5Var.u, j15, j9, true, !z4, z5, yjiVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !fv5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((rn5) fv5Var.get(lbf.d(fv5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j18 = un5Var.u;
            ewaVar = new ewa(j2, j, j18, j18, 0L, j3, true, false, true, yjiVar, i(), null);
        }
        n(ewaVar);
    }
}
