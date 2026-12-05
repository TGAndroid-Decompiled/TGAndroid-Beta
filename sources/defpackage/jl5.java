package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class jl5 extends qh0 {
    public final hd3 i;
    public final p35 j;
    public final il7 k;
    public final st3 l;
    public final fff m;
    public final boolean n;
    public final boolean o;
    public final ld3 p;
    public final long q;
    public hx6 r;
    public hac s;
    public nx6 t;

    static {
        ox6.a("media3.exoplayer.hls");
    }

    public jl5(nx6 nx6Var, p35 p35Var, hd3 hd3Var, il7 il7Var, st3 st3Var, fff fffVar, ld3 ld3Var, long j, boolean z, int i) {
        this.t = nx6Var;
        this.r = nx6Var.c;
        this.j = p35Var;
        this.i = hd3Var;
        this.k = il7Var;
        this.l = st3Var;
        this.m = fffVar;
        this.p = ld3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static dl5 u(rs5 rs5Var, long j) {
        dl5 dl5Var = null;
        for (int i = 0; i < rs5Var.size(); i++) {
            dl5 dl5Var2 = (dl5) rs5Var.get(i);
            if (dl5Var2.e > j) {
                break;
            }
            if (dl5Var2.x) {
                dl5Var = dl5Var2;
            }
        }
        return dl5Var;
    }

    @Override
    public final boolean a(nx6 nx6Var) {
        nx6 i = i();
        ix6 ix6Var = i.b;
        ix6Var.getClass();
        ix6 ix6Var2 = nx6Var.b;
        if (ix6Var2 != null && ix6Var2.a.equals(ix6Var.a) && ix6Var2.e.equals(ix6Var.e) && Objects.equals(ix6Var2.c, ix6Var.c) && i.c.equals(nx6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final gy6 c(d47 d47Var, z17 z17Var, long j) {
        xp b = b(d47Var);
        pt3 pt3Var = new pt3(this.d.c, 0, d47Var);
        hac hacVar = this.s;
        vm8 vm8Var = this.g;
        vm8Var.getClass();
        return new zk5(this.i, this.p, this.j, hacVar, this.l, pt3Var, this.m, b, z17Var, this.k, this.n, this.o ? 1 : 0, vm8Var);
    }

    @Override
    public final synchronized nx6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        ld3 ld3Var = this.p;
        z17 z17Var = ld3Var.h;
        if (z17Var != null) {
            z17Var.g();
        }
        o48 o48Var = ld3Var.x;
        if (o48Var == null) {
            Uri uri = ld3Var.I;
            if (uri != null) {
                ld3Var.i(uri);
                return;
            }
            return;
        }
        throw o48Var;
    }

    @Override
    public final void m(hac hacVar) {
        boolean z;
        this.s = hacVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        vm8 vm8Var = this.g;
        vm8Var.getClass();
        st3 st3Var = this.l;
        st3Var.s(myLooper, vm8Var);
        st3Var.a();
        xp b = b(null);
        ix6 ix6Var = i().b;
        ix6Var.getClass();
        Uri uri = ix6Var.a;
        kc3 kc3Var = this.h;
        kc3Var.getClass();
        Handler q = wjc.q(null);
        ld3 ld3Var = this.p;
        ld3Var.n = q;
        ld3Var.f = b;
        ld3Var.r = this;
        ld3Var.s = kc3Var;
        Map map = Collections.EMPTY_MAP;
        q4f.l(uri, "The uri must be set.");
        q48 q48Var = new q48(((e93) ld3Var.a.a).createDataSource(), new m93(uri, 1, null, map, 0L, -1L, null, 1), 4, ld3Var.b.q());
        if (ld3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        q4f.p(z);
        z17 z17Var = new z17("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ld3Var.h = z17Var;
        z17Var.y0(q48Var, ld3Var, ld3Var.c.v3(q48Var.c));
    }

    @Override
    public final void q() {
        ld3 ld3Var = this.p;
        HashMap hashMap = ld3Var.d;
        ld3Var.I = null;
        ld3Var.J = null;
        ld3Var.w = null;
        xk5 xk5Var = ld3Var.y;
        if (xk5Var != null) {
            xk5Var.f();
        }
        ld3Var.E = null;
        ld3Var.F = null;
        ld3Var.G = null;
        ld3Var.H = null;
        ld3Var.x = null;
        ld3Var.M = -9223372036854775807L;
        ld3Var.h.h0(null);
        ld3Var.h = null;
        for (kd3 kd3Var : hashMap.values()) {
            for (jd3 jd3Var : kd3Var.b.values()) {
                jd3Var.c.h0(null);
            }
        }
        ld3Var.n.removeCallbacksAndMessages(null);
        ld3Var.n = null;
        ld3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(nx6 nx6Var) {
        this.t = nx6Var;
    }

    public final void v(il5 il5Var) {
        long j;
        long j2;
        long j3;
        ita itaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = il5Var.p;
        boolean z3 = il5Var.g;
        rs5 rs5Var = il5Var.r;
        long j10 = il5Var.u;
        long j11 = il5Var.e;
        byte b = il5Var.d;
        long j12 = il5Var.h;
        if (z2) {
            j = wjc.i0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        ld3 ld3Var = this.p;
        ld3Var.w.getClass();
        fff fffVar = new fff((byte) 20);
        if (ld3Var.L) {
            hl5 hl5Var = il5Var.v;
            long j13 = hl5Var.c;
            long j14 = hl5Var.d;
            long j15 = j12 - ld3Var.M;
            boolean z4 = il5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (il5Var.p) {
                j5 = wjc.T(wjc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = wjc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && il5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * il5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = wjc.j(j7, j5, j17);
            hx6 hx6Var = i().c;
            boolean z5 = false;
            if (hx6Var.d == -3.4028235E38f && hx6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            gx6 a = this.r.a();
            a.a = wjc.i0(j18);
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
            hx6 hx6Var2 = new hx6(a);
            this.r = hx6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - wjc.T(hx6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                dl5 u = u(il5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (rs5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    fl5 fl5Var = (fl5) rs5Var.get(wjc.d(rs5Var, Long.valueOf(j11), true));
                    dl5 u2 = u(fl5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = fl5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && il5Var.f) {
                z5 = true;
            }
            itaVar = new ita(j2, j, j4, il5Var.u, j15, j9, true, !z4, z5, fffVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !rs5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((fl5) rs5Var.get(wjc.d(rs5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = il5Var.u;
            itaVar = new ita(j2, j, j19, j19, 0L, j3, true, false, true, fffVar, i(), null);
        }
        n(itaVar);
    }
}
