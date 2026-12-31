package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class rk5 extends li0 {
    public final kc3 i;
    public final tq9 j;
    public final fk7 k;
    public final pt3 l;
    public final rfi m;
    public final boolean n;
    public final boolean o;
    public final oc3 p;
    public final long q;
    public rw6 r;
    public l9f s;
    public ww6 t;

    static {
        xw6.a("media3.exoplayer.hls");
    }

    public rk5(ww6 ww6Var, tq9 tq9Var, kc3 kc3Var, fk7 fk7Var, pt3 pt3Var, rfi rfiVar, oc3 oc3Var, long j, boolean z, int i) {
        this.t = ww6Var;
        this.r = ww6Var.c;
        this.j = tq9Var;
        this.i = kc3Var;
        this.k = fk7Var;
        this.l = pt3Var;
        this.m = rfiVar;
        this.p = oc3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static lk5 u(vr5 vr5Var, long j) {
        lk5 lk5Var = null;
        for (int i = 0; i < vr5Var.size(); i++) {
            lk5 lk5Var2 = (lk5) vr5Var.get(i);
            if (lk5Var2.e > j) {
                break;
            }
            if (lk5Var2.x) {
                lk5Var = lk5Var2;
            }
        }
        return lk5Var;
    }

    @Override
    public final boolean a(ww6 ww6Var) {
        ww6 i = i();
        sw6 sw6Var = i.b;
        sw6Var.getClass();
        sw6 sw6Var2 = ww6Var.b;
        if (sw6Var2 != null && sw6Var2.a.equals(sw6Var.a) && sw6Var2.e.equals(sw6Var.e) && Objects.equals(sw6Var2.c, sw6Var.c) && i.c.equals(ww6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final px6 c(k37 k37Var, oh2 oh2Var, long j) {
        yq b = b(k37Var);
        mt3 mt3Var = new mt3(this.d.c, 0, k37Var);
        l9f l9fVar = this.s;
        sl8 sl8Var = this.g;
        sl8Var.getClass();
        return new hk5(this.i, this.p, this.j, l9fVar, this.l, mt3Var, this.m, b, oh2Var, this.k, this.n, this.o ? 1 : 0, sl8Var);
    }

    @Override
    public final synchronized ww6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        oc3 oc3Var = this.p;
        f17 f17Var = oc3Var.h;
        if (f17Var != null) {
            f17Var.c();
        }
        k48 k48Var = oc3Var.x;
        if (k48Var == null) {
            Uri uri = oc3Var.L;
            if (uri != null) {
                oc3Var.i(uri);
                return;
            }
            return;
        }
        throw k48Var;
    }

    @Override
    public final void m(l9f l9fVar) {
        boolean z;
        this.s = l9fVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        sl8 sl8Var = this.g;
        sl8Var.getClass();
        pt3 pt3Var = this.l;
        pt3Var.r(myLooper, sl8Var);
        pt3Var.a();
        yq b = b(null);
        sw6 sw6Var = i().b;
        sw6Var.getClass();
        Uri uri = sw6Var.a;
        fb3 fb3Var = this.h;
        fb3Var.getClass();
        Handler r = pjf.r(null);
        oc3 oc3Var = this.p;
        oc3Var.n = r;
        oc3Var.f = b;
        oc3Var.r = this;
        oc3Var.s = fb3Var;
        Map map = Collections.EMPTY_MAP;
        a7i.l(uri, "The uri must be set.");
        m48 m48Var = new m48(((r73) oc3Var.a.b).createDataSource(), new z73(uri, 1, null, map, 0L, -1L, null, 1), 4, oc3Var.b.f());
        if (oc3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        f17 f17Var = new f17("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        oc3Var.h = f17Var;
        f17Var.w0(m48Var, oc3Var, oc3Var.c.e(m48Var.c));
    }

    @Override
    public final void q() {
        oc3 oc3Var = this.p;
        HashMap hashMap = oc3Var.d;
        oc3Var.L = null;
        oc3Var.M = null;
        oc3Var.w = null;
        fk5 fk5Var = oc3Var.y;
        if (fk5Var != null) {
            fk5Var.f();
        }
        oc3Var.H = null;
        oc3Var.I = null;
        oc3Var.J = null;
        oc3Var.K = null;
        oc3Var.x = null;
        oc3Var.P = -9223372036854775807L;
        oc3Var.h.f0(null);
        oc3Var.h = null;
        for (nc3 nc3Var : hashMap.values()) {
            for (mc3 mc3Var : nc3Var.b.values()) {
                mc3Var.c.f0(null);
            }
        }
        oc3Var.n.removeCallbacksAndMessages(null);
        oc3Var.n = null;
        oc3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(ww6 ww6Var) {
        this.t = ww6Var;
    }

    public final void v(qk5 qk5Var) {
        long j;
        long j2;
        long j3;
        npa npaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = qk5Var.p;
        boolean z3 = qk5Var.g;
        vr5 vr5Var = qk5Var.r;
        long j10 = qk5Var.u;
        long j11 = qk5Var.e;
        byte b = qk5Var.d;
        long j12 = qk5Var.h;
        if (z2) {
            j = pjf.n0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        oc3 oc3Var = this.p;
        oc3Var.w.getClass();
        hsi hsiVar = new hsi((byte) 21);
        if (oc3Var.O) {
            pk5 pk5Var = qk5Var.v;
            long j13 = pk5Var.c;
            long j14 = pk5Var.d;
            long j15 = j12 - oc3Var.P;
            boolean z4 = qk5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (qk5Var.p) {
                j5 = pjf.X(pjf.G(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = pjf.X(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && qk5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * qk5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long k = pjf.k(j7, j5, j17);
            rw6 rw6Var = i().c;
            boolean z5 = false;
            if (rw6Var.d == -3.4028235E38f && rw6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            qw6 a = this.r.a();
            a.a = pjf.n0(k);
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
            rw6 rw6Var2 = new rw6(a);
            this.r = rw6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - pjf.X(rw6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                lk5 u = u(qk5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (vr5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    nk5 nk5Var = (nk5) vr5Var.get(pjf.d(vr5Var, Long.valueOf(j11), true));
                    lk5 u2 = u(nk5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = nk5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && qk5Var.f) {
                z5 = true;
            }
            npaVar = new npa(j2, j, j4, qk5Var.u, j15, j9, true, !z4, z5, hsiVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !vr5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((nk5) vr5Var.get(pjf.d(vr5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j18 = qk5Var.u;
            npaVar = new npa(j2, j, j18, j18, 0L, j3, true, false, true, hsiVar, i(), null);
        }
        n(npaVar);
    }
}
