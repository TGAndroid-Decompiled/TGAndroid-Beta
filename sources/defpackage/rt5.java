package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class rt5 extends nj0 {
    public final dh3 i;
    public final qb5 j;
    public final ho2 k;
    public final ly3 l;
    public final sye m;
    public final boolean n;
    public final boolean o;
    public final hh3 p;
    public final long q;
    public m67 r;
    public snc s;
    public s67 t;

    static {
        t67.a("media3.exoplayer.hls");
    }

    public rt5(s67 s67Var, qb5 qb5Var, dh3 dh3Var, ho2 ho2Var, ly3 ly3Var, sye syeVar, hh3 hh3Var, long j, boolean z, int i) {
        this.t = s67Var;
        this.r = s67Var.c;
        this.j = qb5Var;
        this.i = dh3Var;
        this.k = ho2Var;
        this.l = ly3Var;
        this.m = syeVar;
        this.p = hh3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static lt5 u(b16 b16Var, long j) {
        lt5 lt5Var = null;
        for (int i = 0; i < b16Var.size(); i++) {
            lt5 lt5Var2 = (lt5) b16Var.get(i);
            if (lt5Var2.e > j) {
                break;
            }
            if (lt5Var2.x) {
                lt5Var = lt5Var2;
            }
        }
        return lt5Var;
    }

    @Override
    public final boolean a(s67 s67Var) {
        s67 i = i();
        n67 n67Var = i.b;
        n67Var.getClass();
        n67 n67Var2 = s67Var.b;
        if (n67Var2 != null && n67Var2.a.equals(n67Var.a) && n67Var2.e.equals(n67Var.e) && Objects.equals(n67Var2.c, n67Var.c) && i.c.equals(s67Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final j77 c(fd7 fd7Var, b73 b73Var, long j) {
        lr b = b(fd7Var);
        iy3 iy3Var = new iy3(this.d.c, 0, fd7Var);
        snc sncVar = this.s;
        jx8 jx8Var = this.g;
        jx8Var.getClass();
        return new ht5(this.i, this.p, this.j, sncVar, this.l, iy3Var, this.m, b, b73Var, this.k, this.n, this.o ? 1 : 0, jx8Var);
    }

    @Override
    public final synchronized s67 i() {
        return this.t;
    }

    @Override
    public final void k() {
        hh3 hh3Var = this.p;
        bb7 bb7Var = hh3Var.h;
        if (bb7Var != null) {
            bb7Var.g();
        }
        bf8 bf8Var = hh3Var.x;
        if (bf8Var == null) {
            Uri uri = hh3Var.L;
            if (uri != null) {
                hh3Var.i(uri);
                return;
            }
            return;
        }
        throw bf8Var;
    }

    @Override
    public final void m(snc sncVar) {
        boolean z;
        this.s = sncVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        jx8 jx8Var = this.g;
        jx8Var.getClass();
        ly3 ly3Var = this.l;
        ly3Var.h0(myLooper, jx8Var);
        ly3Var.d();
        lr b = b(null);
        n67 n67Var = i().b;
        n67Var.getClass();
        Uri uri = n67Var.a;
        yf3 yf3Var = this.h;
        yf3Var.getClass();
        Handler r = ayc.r(null);
        hh3 hh3Var = this.p;
        hh3Var.n = r;
        hh3Var.f = b;
        hh3Var.r = this;
        hh3Var.s = yf3Var;
        Map map = Collections.EMPTY_MAP;
        alf.l(uri, "The uri must be set.");
        df8 df8Var = new df8(((kc3) hh3Var.a.a).createDataSource(), new sc3(uri, 1, null, map, 0L, -1L, null, 1), 4, hh3Var.b.g());
        if (hh3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        bb7 bb7Var = new bb7("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        hh3Var.h = bb7Var;
        bb7Var.C0(df8Var, hh3Var, hh3Var.c.e(df8Var.c));
    }

    @Override
    public final void q() {
        hh3 hh3Var = this.p;
        HashMap hashMap = hh3Var.d;
        hh3Var.L = null;
        hh3Var.M = null;
        hh3Var.w = null;
        ft5 ft5Var = hh3Var.y;
        if (ft5Var != null) {
            ft5Var.f();
        }
        hh3Var.H = null;
        hh3Var.I = null;
        hh3Var.J = null;
        hh3Var.K = null;
        hh3Var.x = null;
        hh3Var.P = -9223372036854775807L;
        hh3Var.h.l0(null);
        hh3Var.h = null;
        for (gh3 gh3Var : hashMap.values()) {
            for (fh3 fh3Var : gh3Var.b.values()) {
                fh3Var.c.l0(null);
            }
        }
        hh3Var.n.removeCallbacksAndMessages(null);
        hh3Var.n = null;
        hh3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(s67 s67Var) {
        this.t = s67Var;
    }

    public final void v(qt5 qt5Var) {
        long j;
        long j2;
        long j3;
        s5b s5bVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = qt5Var.p;
        boolean z3 = qt5Var.g;
        b16 b16Var = qt5Var.r;
        long j10 = qt5Var.u;
        long j11 = qt5Var.e;
        byte b = qt5Var.d;
        long j12 = qt5Var.h;
        if (z2) {
            j = ayc.n0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        hh3 hh3Var = this.p;
        hh3Var.w.getClass();
        vrf vrfVar = new vrf((byte) 21);
        if (hh3Var.O) {
            pt5 pt5Var = qt5Var.v;
            long j13 = pt5Var.c;
            long j14 = pt5Var.d;
            long j15 = j12 - hh3Var.P;
            boolean z4 = qt5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (qt5Var.p) {
                j5 = ayc.X(ayc.G(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = ayc.X(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && qt5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * qt5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long k = ayc.k(j7, j5, j17);
            m67 m67Var = i().c;
            boolean z5 = false;
            if (m67Var.d == -3.4028235E38f && m67Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            l67 a = this.r.a();
            a.a = ayc.n0(k);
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
            m67 m67Var2 = new m67(a);
            this.r = m67Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - ayc.X(m67Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                lt5 u = u(qt5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (b16Var.isEmpty()) {
                    j9 = 0;
                } else {
                    nt5 nt5Var = (nt5) b16Var.get(ayc.d(b16Var, Long.valueOf(j11), true));
                    lt5 u2 = u(nt5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = nt5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && qt5Var.f) {
                z5 = true;
            }
            s5bVar = new s5b(j2, j, j4, qt5Var.u, j15, j9, true, !z4, z5, vrfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !b16Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((nt5) b16Var.get(ayc.d(b16Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j18 = qt5Var.u;
            s5bVar = new s5b(j2, j, j18, j18, 0L, j3, true, false, true, vrfVar, i(), null);
        }
        n(s5bVar);
    }
}
