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
public final class h83 extends ph0 {
    public final HashMap A;
    public js5 B;
    public xf6 C;
    public final Uri D;
    public g93 E;
    public o17 F;
    public t8c G;
    public IOException H;
    public Handler I;
    public y73 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public cx6 R;
    public ww6 S;
    public final boolean i;
    public final e93 j;
    public final aj2 k;
    public final xk7 l;
    public final qt3 m;
    public final rdf n;
    public final hea o;
    public final short p;
    public final int q;
    public final wp r;
    public final h38 s;
    public final ls9 t;
    public final Object u;
    public final SparseArray v;
    public final d83 w;
    public final d83 x;
    public final sfd y;
    public final re6 z;

    static {
        dx6.a("media3.exoplayer.dash");
    }

    public h83(cx6 cx6Var, e93 e93Var, h38 h38Var, aj2 aj2Var, xk7 xk7Var, qt3 qt3Var, rdf rdfVar, long j, long j2) {
        this.R = cx6Var;
        this.S = cx6Var.c;
        Uri uri = cx6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = e93Var;
        this.s = h38Var;
        this.k = aj2Var;
        this.m = qt3Var;
        this.n = rdfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = xk7Var;
        this.o = new hea((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = js5.u(new xf6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new sfd(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new ls9(this, (byte) 25);
        this.z = new uu2(this);
        this.w = new Runnable(this) {
            public final h83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                h83 h83Var = this.b;
                switch (b) {
                    case 0:
                        h83Var.D();
                        return;
                    default:
                        try {
                            h83Var.z(false);
                            return;
                        } catch (Exception e) {
                            h83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final h83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                h83 h83Var = this.b;
                switch (b) {
                    case 0:
                        h83Var.D();
                        return;
                    default:
                        try {
                            h83Var.z(false);
                            return;
                        } catch (Exception e) {
                            h83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(vb8 vb8Var) {
        List list = vb8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((fa) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(w23 w23Var, h38 h38Var) {
        g93 g93Var = this.E;
        Uri parse = Uri.parse(w23Var.c);
        Map map = Collections.EMPTY_MAP;
        w2f.l(parse, "The uri must be set.");
        this.F.y0(new i38(g93Var, new m93(parse, 1, null, map, 0L, -1L, null, 1), 5, h38Var), new e83(this), 1);
    }

    public final xf6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        xf6 xf6Var = this.C;
        if (xf6Var != null && !hashMap.containsKey(xf6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                xf6 xf6Var2 = (xf6) this.B.get(i);
                if (xf6Var2.b.equals(this.C.b)) {
                    this.C = xf6Var2;
                    return xf6Var2;
                }
            }
        }
        xf6 xf6Var3 = (xf6) this.B.get(0);
        xf6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            xf6 xf6Var4 = (xf6) this.B.get(i2);
            Long l = (Long) hashMap.get(xf6Var4.b);
            if (l == null) {
                this.C = xf6Var4;
                return xf6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                xf6Var3 = xf6Var4;
            }
        }
        this.C = xf6Var3;
        return xf6Var3;
    }

    public final synchronized void C(ww6 ww6Var) {
        this.S = ww6Var;
    }

    public final void D() {
        xf6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.V()) {
            return;
        }
        if (this.F.Z()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        w2f.l(uri, "The uri must be set.");
        i38 i38Var = new i38(this.E, new m93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        ls9 ls9Var = this.t;
        this.n.getClass();
        this.F.y0(i38Var, ls9Var, 3);
    }

    @Override
    public final boolean a(cx6 cx6Var) {
        xw6 xw6Var = i().b;
        xw6Var.getClass();
        xw6 xw6Var2 = cx6Var.b;
        if (xw6Var2 != null && xw6Var2.a.equals(xw6Var.a) && xw6Var2.e.equals(xw6Var.e) && Objects.equals(xw6Var2.c, xw6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final ux6 c(s37 s37Var, o17 o17Var, long j) {
        int intValue = ((Integer) s37Var.a).intValue() - this.Q;
        wp b = b(s37Var);
        nt3 nt3Var = new nt3(this.d.c, 0, s37Var);
        int i = this.Q + intValue;
        y73 y73Var = this.J;
        t8c t8cVar = this.G;
        long j2 = this.N;
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        c83 c83Var = new c83(i, y73Var, this.o, intValue, this.k, t8cVar, this.m, nt3Var, this.n, b, j2, this.z, o17Var, this.l, this.y, ol8Var);
        this.v.put(i, c83Var);
        return c83Var;
    }

    @Override
    public final synchronized cx6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.g();
    }

    @Override
    public final void m(t8c t8cVar) {
        this.G = t8cVar;
        Looper myLooper = Looper.myLooper();
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        qt3 qt3Var = this.m;
        qt3Var.s(myLooper, ol8Var);
        qt3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new o17("DashMediaSource");
        this.I = hic.q(null);
        D();
    }

    @Override
    public final void o(ux6 ux6Var) {
        c83 c83Var = (c83) ux6Var;
        ml8 ml8Var = c83Var.y;
        ml8Var.r = true;
        ml8Var.d.removeCallbacksAndMessages(null);
        for (lj2 lj2Var : c83Var.I) {
            lj2Var.C(c83Var);
        }
        c83Var.H = null;
        this.v.remove(c83Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        o17 o17Var = this.F;
        if (o17Var != null) {
            o17Var.h0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = js5.u(new xf6(this.D));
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
        hea heaVar = this.o;
        ((HashMap) heaVar.a).clear();
        ((HashMap) heaVar.b).clear();
        ((HashMap) heaVar.c).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(cx6 cx6Var) {
        this.R = cx6Var;
        this.S = cx6Var.c;
    }

    public final synchronized ww6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        o17 o17Var = this.F;
        e83 e83Var = new e83(this);
        synchronized (qod.b) {
            z = qod.c;
        }
        if (z) {
            e83Var.a();
            return;
        }
        if (o17Var == null) {
            o17Var = new o17("SntpClient");
        }
        o17Var.y0(new kj5((byte) 26), new v59(e83Var, (byte) 11), 1);
    }

    public final void x(i38 i38Var, long j, long j2) {
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        this.n.getClass();
        this.r.o(je6Var, i38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        bmd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h83.z(boolean):void");
    }
}
