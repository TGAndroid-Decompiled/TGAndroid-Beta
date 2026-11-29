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
public final class q73 extends sh0 {
    public final HashMap A;
    public kq5 B;
    public vd6 C;
    public final Uri D;
    public p83 E;
    public oz6 F;
    public w5c G;
    public IOException H;
    public Handler I;
    public h73 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public dv6 R;
    public xu6 S;
    public final boolean i;
    public final n83 j;
    public final si2 k;
    public final vi7 l;
    public final xs3 m;
    public final iaf n;
    public final nba o;
    public final short p;
    public final int q;
    public final kq r;
    public final r08 s;
    public final rk6 t;
    public final Object u;
    public final SparseArray v;
    public final m73 w;
    public final m73 x;
    public final p15 y;
    public final qc6 z;

    static {
        ev6.a("media3.exoplayer.dash");
    }

    public q73(dv6 dv6Var, n83 n83Var, r08 r08Var, si2 si2Var, vi7 vi7Var, xs3 xs3Var, iaf iafVar, long j, long j2) {
        this.R = dv6Var;
        this.S = dv6Var.c;
        Uri uri = dv6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = n83Var;
        this.s = r08Var;
        this.k = si2Var;
        this.m = xs3Var;
        this.n = iafVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = vi7Var;
        this.o = new nba((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = kq5.u(new vd6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new p15(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new rk6(this, (byte) 22);
        this.z = new jcd(this, (byte) 24);
        this.w = new Runnable(this) {
            public final q73 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                q73 q73Var = this.b;
                switch (b) {
                    case 0:
                        q73Var.D();
                        return;
                    default:
                        try {
                            q73Var.z(false);
                            return;
                        } catch (Exception e) {
                            q73Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final q73 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                q73 q73Var = this.b;
                switch (b) {
                    case 0:
                        q73Var.D();
                        return;
                    default:
                        try {
                            q73Var.z(false);
                            return;
                        } catch (Exception e) {
                            q73Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(e98 e98Var) {
        List list = e98Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((fa) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(f23 f23Var, r08 r08Var) {
        p83 p83Var = this.E;
        Uri parse = Uri.parse(f23Var.c);
        Map map = Collections.EMPTY_MAP;
        kze.l(parse, "The uri must be set.");
        this.F.t0(new s08(p83Var, new v83(parse, 1, null, map, 0L, -1L, null, 1), 5, r08Var), new n73(this), 1);
    }

    public final vd6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        vd6 vd6Var = this.C;
        if (vd6Var != null && !hashMap.containsKey(vd6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                vd6 vd6Var2 = (vd6) this.B.get(i);
                if (vd6Var2.b.equals(this.C.b)) {
                    this.C = vd6Var2;
                    return vd6Var2;
                }
            }
        }
        vd6 vd6Var3 = (vd6) this.B.get(0);
        vd6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            vd6 vd6Var4 = (vd6) this.B.get(i2);
            Long l = (Long) hashMap.get(vd6Var4.b);
            if (l == null) {
                this.C = vd6Var4;
                return vd6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                vd6Var3 = vd6Var4;
            }
        }
        this.C = vd6Var3;
        return vd6Var3;
    }

    public final synchronized void C(xu6 xu6Var) {
        this.S = xu6Var;
    }

    public final void D() {
        vd6 B;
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
        kze.l(uri, "The uri must be set.");
        s08 s08Var = new s08(this.E, new v83(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        rk6 rk6Var = this.t;
        this.n.getClass();
        this.F.t0(s08Var, rk6Var, 3);
    }

    @Override
    public final boolean a(dv6 dv6Var) {
        yu6 yu6Var = i().b;
        yu6Var.getClass();
        yu6 yu6Var2 = dv6Var.b;
        if (yu6Var2 != null && yu6Var2.a.equals(yu6Var.a) && yu6Var2.e.equals(yu6Var.e) && Objects.equals(yu6Var2.c, yu6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final vv6 c(s17 s17Var, oz6 oz6Var, long j) {
        int intValue = ((Integer) s17Var.a).intValue() - this.Q;
        kq b = b(s17Var);
        us3 us3Var = new us3(this.d.c, 0, s17Var);
        int i = this.Q + intValue;
        h73 h73Var = this.J;
        w5c w5cVar = this.G;
        long j2 = this.N;
        ti8 ti8Var = this.g;
        ti8Var.getClass();
        l73 l73Var = new l73(i, h73Var, this.o, intValue, this.k, w5cVar, this.m, us3Var, this.n, b, j2, this.z, oz6Var, this.l, this.y, ti8Var);
        this.v.put(i, l73Var);
        return l73Var;
    }

    @Override
    public final synchronized dv6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.g();
    }

    @Override
    public final void m(w5c w5cVar) {
        this.G = w5cVar;
        Looper myLooper = Looper.myLooper();
        ti8 ti8Var = this.g;
        ti8Var.getClass();
        xs3 xs3Var = this.m;
        xs3Var.w(myLooper, ti8Var);
        xs3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new oz6("DashMediaSource");
        this.I = ifc.q(null);
        D();
    }

    @Override
    public final void o(vv6 vv6Var) {
        l73 l73Var = (l73) vv6Var;
        ri8 ri8Var = l73Var.y;
        ri8Var.r = true;
        ri8Var.d.removeCallbacksAndMessages(null);
        for (dj2 dj2Var : l73Var.I) {
            dj2Var.C(l73Var);
        }
        l73Var.H = null;
        this.v.remove(l73Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        oz6 oz6Var = this.F;
        if (oz6Var != null) {
            oz6Var.c0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = kq5.u(new vd6(this.D));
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
        nba nbaVar = this.o;
        ((HashMap) nbaVar.a).clear();
        ((HashMap) nbaVar.b).clear();
        ((HashMap) nbaVar.c).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(dv6 dv6Var) {
        this.R = dv6Var;
        this.S = dv6Var.c;
    }

    public final synchronized xu6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        oz6 oz6Var = this.F;
        n73 n73Var = new n73(this);
        synchronized (bld.b) {
            z = bld.c;
        }
        if (z) {
            n73Var.a();
            return;
        }
        if (oz6Var == null) {
            oz6Var = new oz6("SntpClient");
        }
        oz6Var.t0(new jh5((byte) 26), new e29(n73Var, (byte) 12), 1);
    }

    public final void x(s08 s08Var, long j, long j2) {
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.n.getClass();
        this.r.o(ic6Var, s08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        rid.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q73.z(boolean):void");
    }
}
