package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class sn5 extends bi0 {
    public final ee3 i;
    public final aj9 j;
    public final kn7 k;
    public final pu3 l;
    public final cif m;
    public final boolean n;
    public final boolean o;
    public final ie3 p;
    public final long q;
    public hz6 r;
    public fdc s;
    public nz6 t;

    static {
        oz6.a("media3.exoplayer.hls");
    }

    public sn5(nz6 nz6Var, aj9 aj9Var, ee3 ee3Var, kn7 kn7Var, pu3 pu3Var, cif cifVar, ie3 ie3Var, long j, boolean z, int i) {
        this.t = nz6Var;
        this.r = nz6Var.c;
        this.j = aj9Var;
        this.i = ee3Var;
        this.k = kn7Var;
        this.l = pu3Var;
        this.m = cifVar;
        this.p = ie3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static mn5 u(bv5 bv5Var, long j) {
        mn5 mn5Var = null;
        for (int i = 0; i < bv5Var.size(); i++) {
            mn5 mn5Var2 = (mn5) bv5Var.get(i);
            if (mn5Var2.e > j) {
                break;
            }
            if (mn5Var2.x) {
                mn5Var = mn5Var2;
            }
        }
        return mn5Var;
    }

    @Override
    public final boolean a(nz6 nz6Var) {
        nz6 i = i();
        iz6 iz6Var = i.b;
        iz6Var.getClass();
        iz6 iz6Var2 = nz6Var.b;
        if (iz6Var2 != null && iz6Var2.a.equals(iz6Var.a) && iz6Var2.e.equals(iz6Var.e) && Objects.equals(iz6Var2.c, iz6Var.c) && i.c.equals(nz6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final f07 c(c67 c67Var, y37 y37Var, long j) {
        kq b = b(c67Var);
        mu3 mu3Var = new mu3(this.d.c, 0, c67Var);
        fdc fdcVar = this.s;
        fp8 fp8Var = this.g;
        fp8Var.getClass();
        return new in5(this.i, this.p, this.j, fdcVar, this.l, mu3Var, this.m, b, y37Var, this.k, this.n, this.o ? 1 : 0, fp8Var);
    }

    @Override
    public final synchronized nz6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        ie3 ie3Var = this.p;
        y37 y37Var = ie3Var.h;
        if (y37Var != null) {
            y37Var.b();
        }
        y68 y68Var = ie3Var.x;
        if (y68Var == null) {
            Uri uri = ie3Var.I;
            if (uri != null) {
                ie3Var.j(uri);
                return;
            }
            return;
        }
        throw y68Var;
    }

    @Override
    public final void m(fdc fdcVar) {
        boolean z;
        this.s = fdcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        fp8 fp8Var = this.g;
        fp8Var.getClass();
        pu3 pu3Var = this.l;
        pu3Var.n(myLooper, fp8Var);
        pu3Var.a();
        kq b = b(null);
        iz6 iz6Var = i().b;
        iz6Var.getClass();
        Uri uri = iz6Var.a;
        gd3 gd3Var = this.h;
        gd3Var.getClass();
        Handler q = smc.q(null);
        ie3 ie3Var = this.p;
        ie3Var.n = q;
        ie3Var.f = b;
        ie3Var.r = this;
        ie3Var.s = gd3Var;
        Map map = Collections.EMPTY_MAP;
        o7f.l(uri, "The uri must be set.");
        a78 a78Var = new a78(((aa3) ie3Var.a.a).createDataSource(), new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, ie3Var.b.c());
        if (ie3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        o7f.p(z);
        y37 y37Var = new y37("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ie3Var.h = y37Var;
        y37Var.s0(a78Var, ie3Var, ie3Var.c.v3(a78Var.c));
    }

    @Override
    public final void q() {
        ie3 ie3Var = this.p;
        HashMap hashMap = ie3Var.d;
        ie3Var.I = null;
        ie3Var.J = null;
        ie3Var.w = null;
        gn5 gn5Var = ie3Var.y;
        if (gn5Var != null) {
            gn5Var.f();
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
    public final synchronized void t(nz6 nz6Var) {
        this.t = nz6Var;
    }

    public final void v(rn5 rn5Var) {
        long j;
        long j2;
        long j3;
        awa awaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = rn5Var.p;
        boolean z3 = rn5Var.g;
        bv5 bv5Var = rn5Var.r;
        long j10 = rn5Var.u;
        long j11 = rn5Var.e;
        byte b = rn5Var.d;
        long j12 = rn5Var.h;
        if (z2) {
            j = smc.i0(j12);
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
        cif cifVar = new cif((byte) 20);
        if (ie3Var.L) {
            qn5 qn5Var = rn5Var.v;
            long j13 = qn5Var.c;
            long j14 = qn5Var.d;
            long j15 = j12 - ie3Var.M;
            boolean z4 = rn5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (rn5Var.p) {
                j5 = smc.T(smc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = smc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && rn5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * rn5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = smc.j(j7, j5, j17);
            hz6 hz6Var = i().c;
            boolean z5 = false;
            if (hz6Var.d == -3.4028235E38f && hz6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            gz6 a = this.r.a();
            a.a = smc.i0(j18);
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
            hz6 hz6Var2 = new hz6(a);
            this.r = hz6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - smc.T(hz6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                mn5 u = u(rn5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (bv5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    on5 on5Var = (on5) bv5Var.get(smc.d(bv5Var, Long.valueOf(j11), true));
                    mn5 u2 = u(on5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = on5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && rn5Var.f) {
                z5 = true;
            }
            awaVar = new awa(j2, j, j4, rn5Var.u, j15, j9, true, !z4, z5, cifVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !bv5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((on5) bv5Var.get(smc.d(bv5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = rn5Var.u;
            awaVar = new awa(j2, j, j19, j19, 0L, j3, true, false, true, cifVar, i(), null);
        }
        n(awaVar);
    }
}
