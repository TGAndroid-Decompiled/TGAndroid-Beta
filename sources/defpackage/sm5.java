package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class sm5 extends bi0 {
    public final qd3 i;
    public final a55 j;
    public final hm7 k;
    public final yt3 l;
    public final wff m;
    public final boolean n;
    public final boolean o;
    public final ud3 p;
    public final long q;
    public gy6 r;
    public bbc s;
    public my6 t;

    static {
        ny6.a("media3.exoplayer.hls");
    }

    public sm5(my6 my6Var, a55 a55Var, qd3 qd3Var, hm7 hm7Var, yt3 yt3Var, wff wffVar, ud3 ud3Var, long j, boolean z, int i) {
        this.t = my6Var;
        this.r = my6Var.c;
        this.j = a55Var;
        this.i = qd3Var;
        this.k = hm7Var;
        this.l = yt3Var;
        this.m = wffVar;
        this.p = ud3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static mm5 u(bu5 bu5Var, long j) {
        mm5 mm5Var = null;
        for (int i = 0; i < bu5Var.size(); i++) {
            mm5 mm5Var2 = (mm5) bu5Var.get(i);
            if (mm5Var2.e > j) {
                break;
            }
            if (mm5Var2.x) {
                mm5Var = mm5Var2;
            }
        }
        return mm5Var;
    }

    @Override
    public final boolean a(my6 my6Var) {
        my6 i = i();
        hy6 hy6Var = i.b;
        hy6Var.getClass();
        hy6 hy6Var2 = my6Var.b;
        if (hy6Var2 != null && hy6Var2.a.equals(hy6Var.a) && hy6Var2.e.equals(hy6Var.e) && Objects.equals(hy6Var2.c, hy6Var.c) && i.c.equals(my6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final ez6 c(b57 b57Var, x27 x27Var, long j) {
        jq b = b(b57Var);
        vt3 vt3Var = new vt3(this.d.c, 0, b57Var);
        bbc bbcVar = this.s;
        zn8 zn8Var = this.g;
        zn8Var.getClass();
        return new im5(this.i, this.p, this.j, bbcVar, this.l, vt3Var, this.m, b, x27Var, this.k, this.n, this.o ? 1 : 0, zn8Var);
    }

    @Override
    public final synchronized my6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        ud3 ud3Var = this.p;
        x27 x27Var = ud3Var.h;
        if (x27Var != null) {
            x27Var.f();
        }
        r58 r58Var = ud3Var.x;
        if (r58Var == null) {
            Uri uri = ud3Var.I;
            if (uri != null) {
                ud3Var.j(uri);
                return;
            }
            return;
        }
        throw r58Var;
    }

    @Override
    public final void m(bbc bbcVar) {
        boolean z;
        this.s = bbcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        zn8 zn8Var = this.g;
        zn8Var.getClass();
        yt3 yt3Var = this.l;
        yt3Var.h(myLooper, zn8Var);
        yt3Var.a();
        jq b = b(null);
        hy6 hy6Var = i().b;
        hy6Var.getClass();
        Uri uri = hy6Var.a;
        sc3 sc3Var = this.h;
        sc3Var.getClass();
        Handler q = nkc.q(null);
        ud3 ud3Var = this.p;
        ud3Var.n = q;
        ud3Var.f = b;
        ud3Var.r = this;
        ud3Var.s = sc3Var;
        Map map = Collections.EMPTY_MAP;
        g5f.l(uri, "The uri must be set.");
        t58 t58Var = new t58(((m93) ud3Var.a.a).createDataSource(), new u93(uri, 1, null, map, 0L, -1L, null, 1), 4, ud3Var.b.l());
        if (ud3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        x27 x27Var = new x27("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ud3Var.h = x27Var;
        x27Var.v0(t58Var, ud3Var, ud3Var.c.v3(t58Var.c));
    }

    @Override
    public final void q() {
        ud3 ud3Var = this.p;
        HashMap hashMap = ud3Var.d;
        ud3Var.I = null;
        ud3Var.J = null;
        ud3Var.w = null;
        gm5 gm5Var = ud3Var.y;
        if (gm5Var != null) {
            gm5Var.f();
        }
        ud3Var.E = null;
        ud3Var.F = null;
        ud3Var.G = null;
        ud3Var.H = null;
        ud3Var.x = null;
        ud3Var.M = -9223372036854775807L;
        ud3Var.h.e0(null);
        ud3Var.h = null;
        for (td3 td3Var : hashMap.values()) {
            for (sd3 sd3Var : td3Var.b.values()) {
                sd3Var.c.e0(null);
            }
        }
        ud3Var.n.removeCallbacksAndMessages(null);
        ud3Var.n = null;
        ud3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(my6 my6Var) {
        this.t = my6Var;
    }

    public final void v(rm5 rm5Var) {
        long j;
        long j2;
        long j3;
        mua muaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = rm5Var.p;
        boolean z3 = rm5Var.g;
        bu5 bu5Var = rm5Var.r;
        long j10 = rm5Var.u;
        long j11 = rm5Var.e;
        byte b = rm5Var.d;
        long j12 = rm5Var.h;
        if (z2) {
            j = nkc.i0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        ud3 ud3Var = this.p;
        ud3Var.w.getClass();
        wff wffVar = new wff((byte) 20);
        if (ud3Var.L) {
            qm5 qm5Var = rm5Var.v;
            long j13 = qm5Var.c;
            long j14 = qm5Var.d;
            long j15 = j12 - ud3Var.M;
            boolean z4 = rm5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (rm5Var.p) {
                j5 = nkc.T(nkc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = nkc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && rm5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * rm5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = nkc.j(j7, j5, j17);
            gy6 gy6Var = i().c;
            boolean z5 = false;
            if (gy6Var.d == -3.4028235E38f && gy6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            fy6 a = this.r.a();
            a.a = nkc.i0(j18);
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
            gy6 gy6Var2 = new gy6(a);
            this.r = gy6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - nkc.T(gy6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                mm5 u = u(rm5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (bu5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    om5 om5Var = (om5) bu5Var.get(nkc.d(bu5Var, Long.valueOf(j11), true));
                    mm5 u2 = u(om5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = om5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && rm5Var.f) {
                z5 = true;
            }
            muaVar = new mua(j2, j, j4, rm5Var.u, j15, j9, true, !z4, z5, wffVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !bu5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((om5) bu5Var.get(nkc.d(bu5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = rm5Var.u;
            muaVar = new mua(j2, j, j19, j19, 0L, j3, true, false, true, wffVar, i(), null);
        }
        n(muaVar);
    }
}
