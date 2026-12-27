package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class it5 extends kj0 {
    public final vg3 i;
    public final xv6 j;
    public final zn2 k;
    public final fy3 l;
    public final yhg m;
    public final boolean n;
    public final boolean o;
    public final zg3 p;
    public final long q;
    public f67 r;
    public w6e s;
    public l67 t;

    static {
        m67.a("media3.exoplayer.hls");
    }

    public it5(l67 l67Var, xv6 xv6Var, vg3 vg3Var, zn2 zn2Var, fy3 fy3Var, yhg yhgVar, zg3 zg3Var, long j, boolean z, int i) {
        this.t = l67Var;
        this.r = l67Var.c;
        this.j = xv6Var;
        this.i = vg3Var;
        this.k = zn2Var;
        this.l = fy3Var;
        this.m = yhgVar;
        this.p = zg3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static ct5 u(t06 t06Var, long j) {
        ct5 ct5Var = null;
        for (int i = 0; i < t06Var.size(); i++) {
            ct5 ct5Var2 = (ct5) t06Var.get(i);
            if (ct5Var2.e > j) {
                break;
            }
            if (ct5Var2.x) {
                ct5Var = ct5Var2;
            }
        }
        return ct5Var;
    }

    @Override
    public final boolean a(l67 l67Var) {
        l67 i = i();
        g67 g67Var = i.b;
        g67Var.getClass();
        g67 g67Var2 = l67Var.b;
        if (g67Var2 != null && g67Var2.a.equals(g67Var.a) && g67Var2.e.equals(g67Var.e) && Objects.equals(g67Var2.c, g67Var.c) && i.c.equals(l67Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final c77 c(xc7 xc7Var, t63 t63Var, long j) {
        jr b = b(xc7Var);
        cy3 cy3Var = new cy3(this.d.c, 0, xc7Var);
        w6e w6eVar = this.s;
        ex8 ex8Var = this.g;
        ex8Var.getClass();
        return new ys5(this.i, this.p, this.j, w6eVar, this.l, cy3Var, this.m, b, t63Var, this.k, this.n, this.o ? 1 : 0, ex8Var);
    }

    @Override
    public final synchronized l67 i() {
        return this.t;
    }

    @Override
    public final void k() {
        zg3 zg3Var = this.p;
        ta7 ta7Var = zg3Var.h;
        if (ta7Var != null) {
            ta7Var.b();
        }
        we8 we8Var = zg3Var.x;
        if (we8Var == null) {
            Uri uri = zg3Var.L;
            if (uri != null) {
                zg3Var.i(uri);
                return;
            }
            return;
        }
        throw we8Var;
    }

    @Override
    public final void m(w6e w6eVar) {
        boolean z;
        this.s = w6eVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ex8 ex8Var = this.g;
        ex8Var.getClass();
        fy3 fy3Var = this.l;
        fy3Var.N(myLooper, ex8Var);
        fy3Var.d();
        jr b = b(null);
        g67 g67Var = i().b;
        g67Var.getClass();
        Uri uri = g67Var.a;
        qf3 qf3Var = this.h;
        qf3Var.getClass();
        Handler r = ghe.r(null);
        zg3 zg3Var = this.p;
        zg3Var.n = r;
        zg3Var.f = b;
        zg3Var.r = this;
        zg3Var.s = qf3Var;
        Map map = Collections.EMPTY_MAP;
        i4h.l(uri, "The uri must be set.");
        ye8 ye8Var = new ye8(((cc3) zg3Var.a.a).createDataSource(), new kc3(uri, 1, null, map, 0L, -1L, null, 1), 4, zg3Var.b.g());
        if (zg3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        ta7 ta7Var = new ta7("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        zg3Var.h = ta7Var;
        ta7Var.B0(ye8Var, zg3Var, zg3Var.c.e(ye8Var.c));
    }

    @Override
    public final void q() {
        zg3 zg3Var = this.p;
        HashMap hashMap = zg3Var.d;
        zg3Var.L = null;
        zg3Var.M = null;
        zg3Var.w = null;
        ws5 ws5Var = zg3Var.y;
        if (ws5Var != null) {
            ws5Var.f();
        }
        zg3Var.H = null;
        zg3Var.I = null;
        zg3Var.J = null;
        zg3Var.K = null;
        zg3Var.x = null;
        zg3Var.P = -9223372036854775807L;
        zg3Var.h.i0(null);
        zg3Var.h = null;
        for (yg3 yg3Var : hashMap.values()) {
            for (xg3 xg3Var : yg3Var.b.values()) {
                xg3Var.c.i0(null);
            }
        }
        zg3Var.n.removeCallbacksAndMessages(null);
        zg3Var.n = null;
        zg3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(l67 l67Var) {
        this.t = l67Var;
    }

    public final void v(ht5 ht5Var) {
        long j;
        long j2;
        long j3;
        l5b l5bVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = ht5Var.p;
        boolean z3 = ht5Var.g;
        t06 t06Var = ht5Var.r;
        long j10 = ht5Var.u;
        long j11 = ht5Var.e;
        byte b = ht5Var.d;
        long j12 = ht5Var.h;
        if (z2) {
            j = ghe.n0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        zg3 zg3Var = this.p;
        zg3Var.w.getClass();
        bbh bbhVar = new bbh((byte) 21);
        if (zg3Var.O) {
            gt5 gt5Var = ht5Var.v;
            long j13 = gt5Var.c;
            long j14 = gt5Var.d;
            long j15 = j12 - zg3Var.P;
            boolean z4 = ht5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (ht5Var.p) {
                j5 = ghe.X(ghe.G(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = ghe.X(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && ht5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * ht5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long k = ghe.k(j7, j5, j17);
            f67 f67Var = i().c;
            boolean z5 = false;
            if (f67Var.d == -3.4028235E38f && f67Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            e67 a = this.r.a();
            a.a = ghe.n0(k);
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
            f67 f67Var2 = new f67(a);
            this.r = f67Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - ghe.X(f67Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                ct5 u = u(ht5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (t06Var.isEmpty()) {
                    j9 = 0;
                } else {
                    et5 et5Var = (et5) t06Var.get(ghe.d(t06Var, Long.valueOf(j11), true));
                    ct5 u2 = u(et5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = et5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && ht5Var.f) {
                z5 = true;
            }
            l5bVar = new l5b(j2, j, j4, ht5Var.u, j15, j9, true, !z4, z5, bbhVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !t06Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((et5) t06Var.get(ghe.d(t06Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j18 = ht5Var.u;
            l5bVar = new l5b(j2, j, j18, j18, 0L, j3, true, false, true, bbhVar, i(), null);
        }
        n(l5bVar);
    }
}
