package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class tm5 extends ai0 {
    public final sd3 i;
    public final xu9 j;
    public final um7 k;
    public final au3 l;
    public final egf m;
    public final boolean n;
    public final boolean o;
    public final wd3 p;
    public final long q;
    public sy6 r;
    public hbc s;
    public yy6 t;

    static {
        zy6.a("media3.exoplayer.hls");
    }

    public tm5(yy6 yy6Var, xu9 xu9Var, sd3 sd3Var, um7 um7Var, au3 au3Var, egf egfVar, wd3 wd3Var, long j, boolean z, int i) {
        this.t = yy6Var;
        this.r = yy6Var.c;
        this.j = xu9Var;
        this.i = sd3Var;
        this.k = um7Var;
        this.l = au3Var;
        this.m = egfVar;
        this.p = wd3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static nm5 u(cu5 cu5Var, long j) {
        nm5 nm5Var = null;
        for (int i = 0; i < cu5Var.size(); i++) {
            nm5 nm5Var2 = (nm5) cu5Var.get(i);
            if (nm5Var2.e > j) {
                break;
            }
            if (nm5Var2.x) {
                nm5Var = nm5Var2;
            }
        }
        return nm5Var;
    }

    @Override
    public final boolean a(yy6 yy6Var) {
        yy6 i = i();
        ty6 ty6Var = i.b;
        ty6Var.getClass();
        ty6 ty6Var2 = yy6Var.b;
        if (ty6Var2 != null && ty6Var2.a.equals(ty6Var.a) && ty6Var2.e.equals(ty6Var.e) && Objects.equals(ty6Var2.c, ty6Var.c) && i.c.equals(yy6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final qz6 c(n57 n57Var, j37 j37Var, long j) {
        jq b = b(n57Var);
        xt3 xt3Var = new xt3(this.d.c, 0, n57Var);
        hbc hbcVar = this.s;
        jo8 jo8Var = this.g;
        jo8Var.getClass();
        return new jm5(this.i, this.p, this.j, hbcVar, this.l, xt3Var, this.m, b, j37Var, this.k, this.n, this.o ? 1 : 0, jo8Var);
    }

    @Override
    public final synchronized yy6 i() {
        return this.t;
    }

    @Override
    public final void k() {
        wd3 wd3Var = this.p;
        j37 j37Var = wd3Var.h;
        if (j37Var != null) {
            j37Var.f();
        }
        c68 c68Var = wd3Var.x;
        if (c68Var == null) {
            Uri uri = wd3Var.I;
            if (uri != null) {
                wd3Var.j(uri);
                return;
            }
            return;
        }
        throw c68Var;
    }

    @Override
    public final void m(hbc hbcVar) {
        boolean z;
        this.s = hbcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        jo8 jo8Var = this.g;
        jo8Var.getClass();
        au3 au3Var = this.l;
        au3Var.h(myLooper, jo8Var);
        au3Var.a();
        jq b = b(null);
        ty6 ty6Var = i().b;
        ty6Var.getClass();
        Uri uri = ty6Var.a;
        uc3 uc3Var = this.h;
        uc3Var.getClass();
        Handler q = wkc.q(null);
        wd3 wd3Var = this.p;
        wd3Var.n = q;
        wd3Var.f = b;
        wd3Var.r = this;
        wd3Var.s = uc3Var;
        Map map = Collections.EMPTY_MAP;
        p5f.l(uri, "The uri must be set.");
        e68 e68Var = new e68(((o93) wd3Var.a.b).createDataSource(), new w93(uri, 1, null, map, 0L, -1L, null, 1), 4, wd3Var.b.d());
        if (wd3Var.h == null) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
        j37 j37Var = new j37("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        wd3Var.h = j37Var;
        j37Var.y0(e68Var, wd3Var, wd3Var.c.u3(e68Var.c));
    }

    @Override
    public final void q() {
        wd3 wd3Var = this.p;
        HashMap hashMap = wd3Var.d;
        wd3Var.I = null;
        wd3Var.J = null;
        wd3Var.w = null;
        hm5 hm5Var = wd3Var.y;
        if (hm5Var != null) {
            hm5Var.f();
        }
        wd3Var.E = null;
        wd3Var.F = null;
        wd3Var.G = null;
        wd3Var.H = null;
        wd3Var.x = null;
        wd3Var.M = -9223372036854775807L;
        wd3Var.h.h0(null);
        wd3Var.h = null;
        for (vd3 vd3Var : hashMap.values()) {
            for (ud3 ud3Var : vd3Var.b.values()) {
                ud3Var.c.h0(null);
            }
        }
        wd3Var.n.removeCallbacksAndMessages(null);
        wd3Var.n = null;
        wd3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override
    public final synchronized void t(yy6 yy6Var) {
        this.t = yy6Var;
    }

    public final void v(sm5 sm5Var) {
        long j;
        long j2;
        long j3;
        sua suaVar;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        float f;
        long j8;
        long j9;
        boolean z2 = sm5Var.p;
        boolean z3 = sm5Var.g;
        cu5 cu5Var = sm5Var.r;
        long j10 = sm5Var.u;
        long j11 = sm5Var.e;
        byte b = sm5Var.d;
        long j12 = sm5Var.h;
        if (z2) {
            j = wkc.i0(j12);
        } else {
            j = -9223372036854775807L;
        }
        if (b != 2 && b != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        wd3 wd3Var = this.p;
        wd3Var.w.getClass();
        egf egfVar = new egf((byte) 20);
        if (wd3Var.L) {
            rm5 rm5Var = sm5Var.v;
            long j13 = rm5Var.c;
            long j14 = rm5Var.d;
            long j15 = j12 - wd3Var.M;
            boolean z4 = sm5Var.o;
            if (z4) {
                j4 = j15 + j10;
            } else {
                j4 = -9223372036854775807L;
            }
            if (sm5Var.p) {
                j5 = wkc.T(wkc.E(this.q)) - (j12 + j10);
            } else {
                j5 = 0;
            }
            long j16 = this.r.a;
            if (j16 != -9223372036854775807L) {
                j7 = wkc.T(j16);
            } else {
                if (j11 != -9223372036854775807L) {
                    j6 = j10 - j11;
                } else if (j14 != -9223372036854775807L && sm5Var.n != -9223372036854775807L) {
                    j6 = j14;
                } else if (j13 != -9223372036854775807L) {
                    j6 = j13;
                } else {
                    j6 = 3 * sm5Var.m;
                }
                j7 = j6 + j5;
            }
            long j17 = j10 + j5;
            long j18 = wkc.j(j7, j5, j17);
            sy6 sy6Var = i().c;
            boolean z5 = false;
            if (sy6Var.d == -3.4028235E38f && sy6Var.e == -3.4028235E38f && j13 == -9223372036854775807L && j14 == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            ry6 a = this.r.a();
            a.a = wkc.i0(j18);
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
            sy6 sy6Var2 = new sy6(a);
            this.r = sy6Var2;
            if (j11 == -9223372036854775807L) {
                j11 = j17 - wkc.T(sy6Var2.a);
            }
            if (z3) {
                j9 = j11;
            } else {
                nm5 u = u(sm5Var.s, j11);
                if (u != null) {
                    j8 = u.e;
                } else if (cu5Var.isEmpty()) {
                    j9 = 0;
                } else {
                    pm5 pm5Var = (pm5) cu5Var.get(wkc.d(cu5Var, Long.valueOf(j11), true));
                    nm5 u2 = u(pm5Var.y, j11);
                    if (u2 != null) {
                        j8 = u2.e;
                    } else {
                        j8 = pm5Var.e;
                    }
                }
                j9 = j8;
            }
            if (b == 2 && sm5Var.f) {
                z5 = true;
            }
            suaVar = new sua(j2, j, j4, sm5Var.u, j15, j9, true, !z4, z5, egfVar, i(), this.r);
        } else {
            if (j11 != -9223372036854775807L && !cu5Var.isEmpty()) {
                if (!z3 && j11 != j10) {
                    j11 = ((pm5) cu5Var.get(wkc.d(cu5Var, Long.valueOf(j11), true))).e;
                }
                j3 = j11;
            } else {
                j3 = 0;
            }
            long j19 = sm5Var.u;
            suaVar = new sua(j2, j, j19, j19, 0L, j3, true, false, true, egfVar, i(), null);
        }
        n(suaVar);
    }
}
