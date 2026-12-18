package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class ks5 extends ni0 {
    public final zf3 i;
    public final ha5 j;
    public final en2 k;
    public final dx3 l;
    public final ewe m;
    public final boolean n;
    public final boolean o;
    public final dg3 p;
    public final long q;
    public a57 r;
    public olc s;
    public g57 t;

    static {
        h57.a("media3.exoplayer.hls");
    }

    public ks5(g57 g57Var, ha5 ha5Var, zf3 zf3Var, en2 en2Var, dx3 dx3Var, ewe eweVar, dg3 dg3Var, long j, boolean z, int i) {
        this.t = g57Var;
        this.r = g57Var.c;
        this.j = ha5Var;
        this.i = zf3Var;
        this.k = en2Var;
        this.l = dx3Var;
        this.m = eweVar;
        this.p = dg3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static es5 u(uz5 uz5Var, long j) {
        es5 es5Var = null;
        for (int i = 0; i < uz5Var.size(); i++) {
            es5 es5Var2 = (es5) uz5Var.get(i);
            if (es5Var2.e > j) {
                break;
            }
            if (es5Var2.x) {
                es5Var = es5Var2;
            }
        }
        return es5Var;
    }

    @Override
    public final boolean a(g57 g57Var) {
        g57 i = i();
        b57 b57Var = i.b;
        b57Var.getClass();
        b57 b57Var2 = g57Var.b;
        if (b57Var2 != null && b57Var2.a.equals(b57Var.a) && b57Var2.e.equals(b57Var.e) && Objects.equals(b57Var2.c, b57Var.c) && i.c.equals(g57Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final x57 c(sb7 sb7Var, re3 re3Var, long j) {
        lq b = b(sb7Var);
        ax3 ax3Var = new ax3(this.d.c, 0, sb7Var);
        olc olcVar = this.s;
        wv8 wv8Var = this.g;
        wv8Var.getClass();
        return new as5(this.i, this.p, this.j, olcVar, this.l, ax3Var, this.m, b, re3Var, this.k, this.n, this.o ? 1 : 0, wv8Var);
    }

    @Override
    public final synchronized g57 i() {
        return this.t;
    }

    @Override
    public final void k() {
        dg3 dg3Var = this.p;
        p97 p97Var = dg3Var.h;
        if (p97Var != null) {
            p97Var.g();
        }
        md8 md8Var = dg3Var.x;
        if (md8Var == null) {
            Uri uri = dg3Var.L;
            if (uri != null) {
                dg3Var.i(uri);
                return;
            }
            return;
        }
        throw md8Var;
    }

    @Override
    public final void m(olc olcVar) {
        boolean z;
        this.s = olcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        wv8 wv8Var = this.g;
        wv8Var.getClass();
        dx3 dx3Var = this.l;
        dx3Var.i0(myLooper, wv8Var);
        dx3Var.d();
        lq b = b(null);
        b57 b57Var = i().b;
        b57Var.getClass();
        Uri uri = b57Var.a;
        ve3 ve3Var = this.h;
        ve3Var.getClass();
        Handler r = ovc.r(null);
        dg3 dg3Var = this.p;
        dg3Var.n = r;
        dg3Var.f = b;
        dg3Var.r = this;
        dg3Var.s = ve3Var;
        Map map = Collections.EMPTY_MAP;
        nif.l(uri, "The uri must be set.");
        od8 od8Var = new od8(((gb3) dg3Var.a.a).createDataSource(), new ob3(uri, 1, null, map, 0L, -1L, null, 1), 4, dg3Var.b.m());
        if (dg3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        p97 p97Var = new p97("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        dg3Var.h = p97Var;
        p97Var.A0(od8Var, dg3Var, dg3Var.c.f(od8Var.c));
    }

    @Override
    public final void q() {
        dg3 dg3Var = this.p;
        HashMap hashMap = dg3Var.d;
        dg3Var.L = null;
        dg3Var.M = null;
        dg3Var.w = null;
        yr5 yr5Var = dg3Var.y;
        if (yr5Var != null) {
            yr5Var.f();
        }
        dg3Var.H = null;
        dg3Var.I = null;
        dg3Var.J = null;
        dg3Var.K = null;
        dg3Var.x = null;
        dg3Var.P = -9223372036854775807L;
        dg3Var.h.i0(null);
        dg3Var.h = null;
        for (cg3 cg3Var : hashMap.values()) {
            for (bg3 bg3Var : cg3Var.b.values()) {
                bg3Var.c.i0(null);
            }
        }
        dg3Var.n.removeCallbacksAndMessages(null);
        dg3Var.n = null;
        dg3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(g57 g57Var) {
        this.t = g57Var;
    }

    public final void v(js5 js5Var) {
        long j;
        long j2;
        long j3;
        w3b w3bVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = js5Var.p;
        boolean z3 = js5Var.g;
        uz5 uz5Var = js5Var.r;
        long j10 = js5Var.u;
        long j11 = js5Var.e;
        byte b = js5Var.d;
        long j12 = js5Var.h;
        if (z2) {
            j = ovc.n0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        dg3 dg3Var = this.p;
        dg3Var.w.getClass();
        ipf ipfVar = new ipf((byte) 21);
        if (dg3Var.O) {
            is5 is5Var = js5Var.v;
            long j13 = is5Var.c;
            long j14 = is5Var.d;
            long j15 = j12 - dg3Var.P;
            boolean z4 = js5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (js5Var.p) {
                j5 = ovc.X(ovc.G(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = ovc.X(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && js5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * js5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long k = ovc.k(j7, j5, j17);
            a57 a57Var = i().c;
            boolean z5 = false;
            if (a57Var.d == -3.4028235E38f && a57Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            z47 a = this.r.a();
            a.a = ovc.n0(k);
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
            a57 a57Var2 = new a57(a);
            this.r = a57Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - ovc.X(a57Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                es5 u = u(js5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (uz5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    gs5 gs5Var = (gs5) uz5Var.get(ovc.d(uz5Var, Long.valueOf(j11), true));
                    es5 u2 = u(gs5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = gs5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && js5Var.f) {
                z5 = true;
            }
            w3bVar = new w3b(j2, j, j4, js5Var.u, j15, j9, true, !z4, z5, ipfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !uz5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((gs5) uz5Var.get(ovc.d(uz5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j18 = js5Var.u;
            w3bVar = new w3b(j2, j, j18, j18, 0L, j3, true, false, true, ipfVar, i(), null);
        }
        n(w3bVar);
    }
}
