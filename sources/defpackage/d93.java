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
public final class d93 extends bi0 {
    public final HashMap A;
    public yu5 B;
    public pi6 C;
    public final Uri D;
    public ca3 E;
    public v37 F;
    public bdc G;
    public IOException H;
    public Handler I;
    public u83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public kz6 R;
    public ez6 S;
    public final boolean i;
    public final aa3 j;
    public final vj2 k;
    public final hn7 l;
    public final ou3 m;
    public final yhf n;
    public final zha o;
    public final short p;
    public final int q;
    public final kq r;
    public final w68 s;
    public final pv2 t;
    public final Object u;
    public final SparseArray v;
    public final z83 w;
    public final z83 x;
    public final yv9 y;
    public final jh6 z;

    static {
        lz6.a("media3.exoplayer.dash");
    }

    public d93(kz6 kz6Var, aa3 aa3Var, w68 w68Var, vj2 vj2Var, hn7 hn7Var, ou3 ou3Var, yhf yhfVar, long j, long j2) {
        this.R = kz6Var;
        this.S = kz6Var.c;
        Uri uri = kz6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = aa3Var;
        this.s = w68Var;
        this.k = vj2Var;
        this.m = ou3Var;
        this.n = yhfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = hn7Var;
        this.o = new zha((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = yu5.u(new pi6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new yv9(this, (byte) 28);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new pv2(this);
        this.z = new xi9(this);
        this.w = new Runnable(this) {
            public final d93 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                d93 d93Var = this.b;
                switch (b) {
                    case 0:
                        d93Var.D();
                        return;
                    default:
                        try {
                            d93Var.z(false);
                            return;
                        } catch (Exception e) {
                            d93Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final d93 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                d93 d93Var = this.b;
                switch (b) {
                    case 0:
                        d93Var.D();
                        return;
                    default:
                        try {
                            d93Var.z(false);
                            return;
                        } catch (Exception e) {
                            d93Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(lf8 lf8Var) {
        List list = lf8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, w68 w68Var) {
        ca3 ca3Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        k7f.l(parse, "The uri must be set.");
        this.F.s0(new x68(ca3Var, new ia3(parse, 1, null, map, 0L, -1L, null, 1), 5, w68Var), new a93(this), 1);
    }

    public final pi6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        pi6 pi6Var = this.C;
        if (pi6Var != null && !hashMap.containsKey(pi6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                pi6 pi6Var2 = (pi6) this.B.get(i);
                if (pi6Var2.b.equals(this.C.b)) {
                    this.C = pi6Var2;
                    return pi6Var2;
                }
            }
        }
        pi6 pi6Var3 = (pi6) this.B.get(0);
        pi6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            pi6 pi6Var4 = (pi6) this.B.get(i2);
            Long l = (Long) hashMap.get(pi6Var4.b);
            if (l == null) {
                this.C = pi6Var4;
                return pi6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                pi6Var3 = pi6Var4;
            }
        }
        this.C = pi6Var3;
        return pi6Var3;
    }

    public final synchronized void C(ez6 ez6Var) {
        this.S = ez6Var;
    }

    public final void D() {
        pi6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.T()) {
            return;
        }
        if (this.F.Y()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        k7f.l(uri, "The uri must be set.");
        x68 x68Var = new x68(this.E, new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        pv2 pv2Var = this.t;
        this.n.getClass();
        this.F.s0(x68Var, pv2Var, 3);
    }

    @Override
    public final boolean a(kz6 kz6Var) {
        fz6 fz6Var = i().b;
        fz6Var.getClass();
        fz6 fz6Var2 = kz6Var.b;
        if (fz6Var2 != null && fz6Var2.a.equals(fz6Var.a) && fz6Var2.e.equals(fz6Var.e) && Objects.equals(fz6Var2.c, fz6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final c07 c(z57 z57Var, v37 v37Var, long j) {
        int intValue = ((Integer) z57Var.a).intValue() - this.Q;
        kq b = b(z57Var);
        lu3 lu3Var = new lu3(this.d.c, 0, z57Var);
        int i = this.Q + intValue;
        u83 u83Var = this.J;
        bdc bdcVar = this.G;
        long j2 = this.N;
        cp8 cp8Var = this.g;
        cp8Var.getClass();
        y83 y83Var = new y83(i, u83Var, this.o, intValue, this.k, bdcVar, this.m, lu3Var, this.n, b, j2, this.z, v37Var, this.l, this.y, cp8Var);
        this.v.put(i, y83Var);
        return y83Var;
    }

    @Override
    public final synchronized kz6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.b();
    }

    @Override
    public final void m(bdc bdcVar) {
        this.G = bdcVar;
        Looper myLooper = Looper.myLooper();
        cp8 cp8Var = this.g;
        cp8Var.getClass();
        ou3 ou3Var = this.m;
        ou3Var.n(myLooper, cp8Var);
        ou3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new v37("DashMediaSource");
        this.I = nmc.q(null);
        D();
    }

    @Override
    public final void o(c07 c07Var) {
        y83 y83Var = (y83) c07Var;
        ap8 ap8Var = y83Var.y;
        ap8Var.r = true;
        ap8Var.d.removeCallbacksAndMessages(null);
        for (gk2 gk2Var : y83Var.I) {
            gk2Var.F(y83Var);
        }
        y83Var.H = null;
        this.v.remove(y83Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        v37 v37Var = this.F;
        if (v37Var != null) {
            v37Var.d0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = yu5.u(new pi6(this.D));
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
        zha zhaVar = this.o;
        ((HashMap) zhaVar.b).clear();
        ((HashMap) zhaVar.c).clear();
        ((HashMap) zhaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(kz6 kz6Var) {
        this.R = kz6Var;
        this.S = kz6Var.c;
    }

    public final synchronized ez6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        v37 v37Var = this.F;
        a93 a93Var = new a93(this);
        synchronized (xsd.b) {
            z = xsd.c;
        }
        if (z) {
            a93Var.a();
            return;
        }
        if (v37Var == null) {
            v37Var = new v37("SntpClient");
        }
        v37Var.s0(new zl5((byte) 26), new r89(a93Var, (byte) 12), 1);
    }

    public final void x(x68 x68Var, long j, long j2) {
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.n.getClass();
        this.r.o(bh6Var, x68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        jqd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d93.z(boolean):void");
    }
}
