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
    public zu5 B;
    public qi6 C;
    public final Uri D;
    public ca3 E;
    public w37 F;
    public ddc G;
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
    public lz6 R;
    public fz6 S;
    public final boolean i;
    public final aa3 j;
    public final vj2 k;
    public final in7 l;
    public final pu3 m;
    public final aif n;
    public final aia o;
    public final short p;
    public final int q;
    public final kq r;
    public final x68 s;
    public final pv2 t;
    public final Object u;
    public final SparseArray v;
    public final z83 w;
    public final z83 x;
    public final zv9 y;
    public final kh6 z;

    static {
        mz6.a("media3.exoplayer.dash");
    }

    public d93(lz6 lz6Var, aa3 aa3Var, x68 x68Var, vj2 vj2Var, in7 in7Var, pu3 pu3Var, aif aifVar, long j, long j2) {
        this.R = lz6Var;
        this.S = lz6Var.c;
        Uri uri = lz6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = aa3Var;
        this.s = x68Var;
        this.k = vj2Var;
        this.m = pu3Var;
        this.n = aifVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = in7Var;
        this.o = new aia((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = zu5.u(new qi6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new zv9(this, (byte) 28);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new pv2(this);
        this.z = new yi9(this);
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

    public static boolean v(mf8 mf8Var) {
        List list = mf8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, x68 x68Var) {
        ca3 ca3Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        m7f.l(parse, "The uri must be set.");
        this.F.s0(new y68(ca3Var, new ia3(parse, 1, null, map, 0L, -1L, null, 1), 5, x68Var), new a93(this), 1);
    }

    public final qi6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        qi6 qi6Var = this.C;
        if (qi6Var != null && !hashMap.containsKey(qi6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                qi6 qi6Var2 = (qi6) this.B.get(i);
                if (qi6Var2.b.equals(this.C.b)) {
                    this.C = qi6Var2;
                    return qi6Var2;
                }
            }
        }
        qi6 qi6Var3 = (qi6) this.B.get(0);
        qi6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            qi6 qi6Var4 = (qi6) this.B.get(i2);
            Long l = (Long) hashMap.get(qi6Var4.b);
            if (l == null) {
                this.C = qi6Var4;
                return qi6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                qi6Var3 = qi6Var4;
            }
        }
        this.C = qi6Var3;
        return qi6Var3;
    }

    public final synchronized void C(fz6 fz6Var) {
        this.S = fz6Var;
    }

    public final void D() {
        qi6 B;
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
        m7f.l(uri, "The uri must be set.");
        y68 y68Var = new y68(this.E, new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        pv2 pv2Var = this.t;
        this.n.getClass();
        this.F.s0(y68Var, pv2Var, 3);
    }

    @Override
    public final boolean a(lz6 lz6Var) {
        gz6 gz6Var = i().b;
        gz6Var.getClass();
        gz6 gz6Var2 = lz6Var.b;
        if (gz6Var2 != null && gz6Var2.a.equals(gz6Var.a) && gz6Var2.e.equals(gz6Var.e) && Objects.equals(gz6Var2.c, gz6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final d07 c(a67 a67Var, w37 w37Var, long j) {
        int intValue = ((Integer) a67Var.a).intValue() - this.Q;
        kq b = b(a67Var);
        mu3 mu3Var = new mu3(this.d.c, 0, a67Var);
        int i = this.Q + intValue;
        u83 u83Var = this.J;
        ddc ddcVar = this.G;
        long j2 = this.N;
        dp8 dp8Var = this.g;
        dp8Var.getClass();
        y83 y83Var = new y83(i, u83Var, this.o, intValue, this.k, ddcVar, this.m, mu3Var, this.n, b, j2, this.z, w37Var, this.l, this.y, dp8Var);
        this.v.put(i, y83Var);
        return y83Var;
    }

    @Override
    public final synchronized lz6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.b();
    }

    @Override
    public final void m(ddc ddcVar) {
        this.G = ddcVar;
        Looper myLooper = Looper.myLooper();
        dp8 dp8Var = this.g;
        dp8Var.getClass();
        pu3 pu3Var = this.m;
        pu3Var.n(myLooper, dp8Var);
        pu3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new w37("DashMediaSource");
        this.I = pmc.q(null);
        D();
    }

    @Override
    public final void o(d07 d07Var) {
        y83 y83Var = (y83) d07Var;
        bp8 bp8Var = y83Var.y;
        bp8Var.r = true;
        bp8Var.d.removeCallbacksAndMessages(null);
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
        w37 w37Var = this.F;
        if (w37Var != null) {
            w37Var.d0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = zu5.u(new qi6(this.D));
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
        aia aiaVar = this.o;
        ((HashMap) aiaVar.b).clear();
        ((HashMap) aiaVar.c).clear();
        ((HashMap) aiaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(lz6 lz6Var) {
        this.R = lz6Var;
        this.S = lz6Var.c;
    }

    public final synchronized fz6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        w37 w37Var = this.F;
        a93 a93Var = new a93(this);
        synchronized (zsd.b) {
            z = zsd.c;
        }
        if (z) {
            a93Var.a();
            return;
        }
        if (w37Var == null) {
            w37Var = new w37("SntpClient");
        }
        w37Var.s0(new am5((byte) 26), new s89(a93Var, (byte) 12), 1);
    }

    public final void x(y68 y68Var, long j, long j2) {
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        this.n.getClass();
        this.r.o(ch6Var, y68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        lqd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d93.z(boolean):void");
    }
}
