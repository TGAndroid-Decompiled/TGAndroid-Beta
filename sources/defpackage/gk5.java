package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class gk5 extends ch0 {
    public final oc3 i;
    public final l25 j;
    public final dk7 k;
    public final ws3 l;
    public final rcf m;
    public final boolean n;
    public final boolean o;
    public final sc3 p;
    public final long q;
    public cw6 r;
    public a8c s;
    public iw6 t;

    static {
        jw6.a("media3.exoplayer.hls");
    }

    public gk5(iw6 iw6Var, l25 l25Var, oc3 oc3Var, dk7 dk7Var, ws3 ws3Var, rcf rcfVar, sc3 sc3Var, long j, boolean z, int i) {
        this.t = iw6Var;
        this.r = iw6Var.c;
        this.j = l25Var;
        this.i = oc3Var;
        this.k = dk7Var;
        this.l = ws3Var;
        this.m = rcfVar;
        this.p = sc3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static ak5 u(or5 or5Var, long j) {
        ak5 ak5Var = null;
        for (int i = 0; i < or5Var.size(); i++) {
            ak5 ak5Var2 = (ak5) or5Var.get(i);
            if (ak5Var2.e > j) {
                break;
            }
            if (ak5Var2.x) {
                ak5Var = ak5Var2;
            }
        }
        return ak5Var;
    }

    @Override
    public final boolean a(iw6 iw6Var) {
        iw6 i = i();
        dw6 dw6Var = i.b;
        dw6Var.getClass();
        dw6 dw6Var2 = iw6Var.b;
        if (dw6Var2 != null && dw6Var2.a.equals(dw6Var.a) && dw6Var2.e.equals(dw6Var.e) && Objects.equals(dw6Var2.c, dw6Var.c) && i.c.equals(iw6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final bx6 c(y27 y27Var, u07 u07Var, long j) {
        jp b = b(y27Var);
        ts3 ts3Var = new ts3(this.d.c, 0, y27Var);
        a8c a8cVar = this.s;
        yk8 yk8Var = this.g;
        yk8Var.getClass();
        return new wj5(this.i, this.p, this.j, a8cVar, this.l, ts3Var, this.m, b, u07Var, this.k, this.n, this.o ? 1 : 0, yk8Var);
    }

    @Override
    public final synchronized iw6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        sc3 sc3Var = this.p;
        u07 u07Var = sc3Var.h;
        if (u07Var != null) {
            u07Var.g();
        }
        q28 q28Var = sc3Var.x;
        if (q28Var == null) {
            Uri uri = sc3Var.I;
            if (uri != null) {
                sc3Var.i(uri);
                return;
            }
            return;
        }
        throw q28Var;
    }

    @Override
    public final void m(a8c a8cVar) {
        boolean z;
        this.s = a8cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        yk8 yk8Var = this.g;
        yk8Var.getClass();
        ws3 ws3Var = this.l;
        ws3Var.w(myLooper, yk8Var);
        ws3Var.a();
        jp b = b(null);
        dw6 dw6Var = i().b;
        dw6Var.getClass();
        Uri uri = dw6Var.a;
        rb3 rb3Var = this.h;
        rb3Var.getClass();
        Handler q = mhc.q(null);
        sc3 sc3Var = this.p;
        sc3Var.n = q;
        sc3Var.f = b;
        sc3Var.r = this;
        sc3Var.s = rb3Var;
        Map map = Collections.EMPTY_MAP;
        y1f.l(uri, "The uri must be set.");
        s28 s28Var = new s28(((l83) sc3Var.a.a).createDataSource(), new t83(uri, 1, null, map, 0L, -1L, null, 1), 4, sc3Var.b.f());
        if (sc3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        y1f.p(z);
        u07 u07Var = new u07("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        sc3Var.h = u07Var;
        u07Var.x0(s28Var, sc3Var, sc3Var.c.v3(s28Var.c));
    }

    @Override
    public final void q() {
        sc3 sc3Var = this.p;
        HashMap hashMap = sc3Var.d;
        sc3Var.I = null;
        sc3Var.J = null;
        sc3Var.w = null;
        uj5 uj5Var = sc3Var.y;
        if (uj5Var != null) {
            uj5Var.f();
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
    public final synchronized void t(iw6 iw6Var) {
        this.t = iw6Var;
    }

    public final void v(fk5 fk5Var) {
        long j;
        long j2;
        long j3;
        gra graVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = fk5Var.p;
        boolean z3 = fk5Var.g;
        or5 or5Var = fk5Var.r;
        long j10 = fk5Var.u;
        long j11 = fk5Var.e;
        byte b = fk5Var.d;
        long j12 = fk5Var.h;
        if (z2) {
            j = mhc.i0(j12);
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
        rcf rcfVar = new rcf((byte) 20);
        if (sc3Var.L) {
            ek5 ek5Var = fk5Var.v;
            long j13 = ek5Var.c;
            long j14 = ek5Var.d;
            long j15 = j12 - sc3Var.M;
            boolean z4 = fk5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (fk5Var.p) {
                j5 = mhc.T(mhc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = mhc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && fk5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * fk5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = mhc.j(j7, j5, j17);
            cw6 cw6Var = i().c;
            boolean z5 = false;
            if (cw6Var.d == -3.4028235E38f && cw6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            bw6 a = this.r.a();
            a.a = mhc.i0(j18);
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
            cw6 cw6Var2 = new cw6(a);
            this.r = cw6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - mhc.T(cw6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                ak5 u = u(fk5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (or5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    ck5 ck5Var = (ck5) or5Var.get(mhc.d(or5Var, Long.valueOf(j11), true));
                    ak5 u2 = u(ck5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = ck5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && fk5Var.f) {
                z5 = true;
            }
            graVar = new gra(j2, j, j4, fk5Var.u, j15, j9, true, !z4, z5, rcfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !or5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((ck5) or5Var.get(mhc.d(or5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = fk5Var.u;
            graVar = new gra(j2, j, j19, j19, 0L, j3, true, false, true, rcfVar, i(), null);
        }
        n(graVar);
    }
}
