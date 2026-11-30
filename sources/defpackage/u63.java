package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import j$.util.Objects;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
public final class u63 extends rg0 {
    public final HashMap A;
    public sq5 B;
    public fe6 C;
    public final Uri D;
    public t73 E;
    public wz6 F;
    public t6c G;
    public IOException H;
    public Handler I;
    public l63 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public lv6 R;
    public fv6 S;
    public final boolean i;
    public final r73 j;
    public final vz6 k;
    public final cj7 l;
    public final cs3 m;
    public final obf n;
    public final nca o;
    public final short p;
    public final int q;
    public final kp r;
    public final m18 s;
    public final al6 t;
    public final Object u;
    public final SparseArray v;
    public final q63 w;
    public final q63 x;
    public final o15 y;
    public final zc6 z;

    static {
        mv6.a("media3.exoplayer.dash");
    }

    public u63(lv6 lv6Var, r73 r73Var, m18 m18Var, vz6 vz6Var, cj7 cj7Var, cs3 cs3Var, obf obfVar, long j, long j2) {
        this.R = lv6Var;
        this.S = lv6Var.c;
        Uri uri = lv6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = r73Var;
        this.s = m18Var;
        this.k = vz6Var;
        this.m = cs3Var;
        this.n = obfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = cj7Var;
        this.o = new nca((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = sq5.u(new fe6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new o15(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new al6(this, (byte) 22);
        this.z = new pdd(this, (byte) 24);
        this.w = new Runnable(this) {
            public final u63 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                u63 u63Var = this.b;
                switch (b) {
                    case 0:
                        u63Var.D();
                        return;
                    default:
                        try {
                            u63Var.z(false);
                            return;
                        } catch (Exception e) {
                            u63Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final u63 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                u63 u63Var = this.b;
                switch (b) {
                    case 0:
                        u63Var.D();
                        return;
                    default:
                        try {
                            u63Var.z(false);
                            return;
                        } catch (Exception e) {
                            u63Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(aa8 aa8Var) {
        List list = aa8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((fa) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, m18 m18Var) {
        t73 t73Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        u0f.l(parse, "The uri must be set.");
        this.F.t0(new n18(t73Var, new z73(parse, 1, null, map, 0L, -1L, null, 1), 5, m18Var), new r63(this), 1);
    }

    public final fe6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        fe6 fe6Var = this.C;
        if (fe6Var != null && !hashMap.containsKey(fe6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                fe6 fe6Var2 = (fe6) this.B.get(i);
                if (fe6Var2.b.equals(this.C.b)) {
                    this.C = fe6Var2;
                    return fe6Var2;
                }
            }
        }
        fe6 fe6Var3 = (fe6) this.B.get(0);
        fe6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            fe6 fe6Var4 = (fe6) this.B.get(i2);
            Long l = (Long) hashMap.get(fe6Var4.b);
            if (l == null) {
                this.C = fe6Var4;
                return fe6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                fe6Var3 = fe6Var4;
            }
        }
        this.C = fe6Var3;
        return fe6Var3;
    }

    public final synchronized void C(fv6 fv6Var) {
        this.S = fv6Var;
    }

    public final void D() {
        fe6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.T()) {
            return;
        }
        if (this.F.X()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        u0f.l(uri, "The uri must be set.");
        n18 n18Var = new n18(this.E, new z73(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        al6 al6Var = this.t;
        this.n.getClass();
        this.F.t0(n18Var, al6Var, 3);
    }

    @Override
    public final boolean a(lv6 lv6Var) {
        gv6 gv6Var = i().b;
        gv6Var.getClass();
        gv6 gv6Var2 = lv6Var.b;
        if (gv6Var2 != null && gv6Var2.a.equals(gv6Var.a) && gv6Var2.e.equals(gv6Var.e) && Objects.equals(gv6Var2.c, gv6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final ew6 c(a27 a27Var, wz6 wz6Var, long j) {
        int intValue = ((Integer) a27Var.a).intValue() - this.Q;
        kp b = b(a27Var);
        zr3 zr3Var = new zr3(this.d.c, 0, a27Var);
        int i = this.Q + intValue;
        l63 l63Var = this.J;
        t6c t6cVar = this.G;
        long j2 = this.N;
        sj8 sj8Var = this.g;
        sj8Var.getClass();
        p63 p63Var = new p63(i, l63Var, this.o, intValue, this.k, t6cVar, this.m, zr3Var, this.n, b, j2, this.z, wz6Var, this.l, this.y, sj8Var);
        this.v.put(i, p63Var);
        return p63Var;
    }

    @Override
    public final synchronized lv6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.g();
    }

    @Override
    public final void m(t6c t6cVar) {
        this.G = t6cVar;
        Looper myLooper = Looper.myLooper();
        sj8 sj8Var = this.g;
        sj8Var.getClass();
        cs3 cs3Var = this.m;
        cs3Var.s(myLooper, sj8Var);
        cs3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new wz6("DashMediaSource");
        this.I = egc.q(null);
        D();
    }

    @Override
    public final void o(ew6 ew6Var) {
        p63 p63Var = (p63) ew6Var;
        qj8 qj8Var = p63Var.y;
        qj8Var.r = true;
        qj8Var.d.removeCallbacksAndMessages(null);
        for (fi2 fi2Var : p63Var.I) {
            fi2Var.C(p63Var);
        }
        p63Var.H = null;
        this.v.remove(p63Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        wz6 wz6Var = this.F;
        if (wz6Var != null) {
            wz6Var.c0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = sq5.u(new fe6(this.D));
            this.A.clear();
            this.C = null;
        }
        this.H = null;
        Handler handler = this.I;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.I = null;
        }
        this.N = -9223372036854775807L;
        this.O = 0;
        this.P = -9223372036854775807L;
        this.v.clear();
        nca ncaVar = this.o;
        ((HashMap) ncaVar.a).clear();
        ((HashMap) ncaVar.b).clear();
        ((HashMap) ncaVar.c).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(lv6 lv6Var) {
        this.R = lv6Var;
        this.S = lv6Var.c;
    }

    public final synchronized fv6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        wz6 wz6Var = this.F;
        r63 r63Var = new r63(this);
        synchronized (lmd.b) {
            z = lmd.c;
        }
        if (z) {
            r63Var.a();
            return;
        }
        if (wz6Var == null) {
            wz6Var = new wz6("SntpClient");
        }
        wz6Var.t0(new sh5((byte) 26), new d39(r63Var, (byte) 12), 1);
    }

    public final void x(n18 n18Var, long j, long j2) {
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.n.getClass();
        this.r.o(rc6Var, n18Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        xjd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u63.z(boolean):void");
    }
}
