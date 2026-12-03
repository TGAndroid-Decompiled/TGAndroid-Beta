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
    public is5 B;
    public wf6 C;
    public final Uri D;
    public g93 E;
    public n17 F;
    public s8c G;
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
    public bx6 R;
    public vw6 S;
    public final boolean i;
    public final e93 j;
    public final aj2 k;
    public final wk7 l;
    public final qt3 m;
    public final qdf n;
    public final gea o;
    public final short p;
    public final int q;
    public final wp r;
    public final g38 s;
    public final ks9 t;
    public final Object u;
    public final SparseArray v;
    public final d83 w;
    public final d83 x;
    public final rfd y;
    public final qe6 z;

    static {
        cx6.a("media3.exoplayer.dash");
    }

    public h83(bx6 bx6Var, e93 e93Var, g38 g38Var, aj2 aj2Var, wk7 wk7Var, qt3 qt3Var, qdf qdfVar, long j, long j2) {
        this.R = bx6Var;
        this.S = bx6Var.c;
        Uri uri = bx6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = e93Var;
        this.s = g38Var;
        this.k = aj2Var;
        this.m = qt3Var;
        this.n = qdfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = wk7Var;
        this.o = new gea((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = is5.u(new wf6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new rfd(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new ks9(this, (byte) 25);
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

    public static boolean v(ub8 ub8Var) {
        List list = ub8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((fa) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(w23 w23Var, g38 g38Var) {
        g93 g93Var = this.E;
        Uri parse = Uri.parse(w23Var.c);
        Map map = Collections.EMPTY_MAP;
        v2f.l(parse, "The uri must be set.");
        this.F.y0(new h38(g93Var, new m93(parse, 1, null, map, 0L, -1L, null, 1), 5, g38Var), new e83(this), 1);
    }

    public final wf6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        wf6 wf6Var = this.C;
        if (wf6Var != null && !hashMap.containsKey(wf6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                wf6 wf6Var2 = (wf6) this.B.get(i);
                if (wf6Var2.b.equals(this.C.b)) {
                    this.C = wf6Var2;
                    return wf6Var2;
                }
            }
        }
        wf6 wf6Var3 = (wf6) this.B.get(0);
        wf6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            wf6 wf6Var4 = (wf6) this.B.get(i2);
            Long l = (Long) hashMap.get(wf6Var4.b);
            if (l == null) {
                this.C = wf6Var4;
                return wf6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                wf6Var3 = wf6Var4;
            }
        }
        this.C = wf6Var3;
        return wf6Var3;
    }

    public final synchronized void C(vw6 vw6Var) {
        this.S = vw6Var;
    }

    public final void D() {
        wf6 B;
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
        v2f.l(uri, "The uri must be set.");
        h38 h38Var = new h38(this.E, new m93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        ks9 ks9Var = this.t;
        this.n.getClass();
        this.F.y0(h38Var, ks9Var, 3);
    }

    @Override
    public final boolean a(bx6 bx6Var) {
        ww6 ww6Var = i().b;
        ww6Var.getClass();
        ww6 ww6Var2 = bx6Var.b;
        if (ww6Var2 != null && ww6Var2.a.equals(ww6Var.a) && ww6Var2.e.equals(ww6Var.e) && Objects.equals(ww6Var2.c, ww6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final tx6 c(r37 r37Var, n17 n17Var, long j) {
        int intValue = ((Integer) r37Var.a).intValue() - this.Q;
        wp b = b(r37Var);
        nt3 nt3Var = new nt3(this.d.c, 0, r37Var);
        int i = this.Q + intValue;
        y73 y73Var = this.J;
        s8c s8cVar = this.G;
        long j2 = this.N;
        nl8 nl8Var = this.g;
        nl8Var.getClass();
        c83 c83Var = new c83(i, y73Var, this.o, intValue, this.k, s8cVar, this.m, nt3Var, this.n, b, j2, this.z, n17Var, this.l, this.y, nl8Var);
        this.v.put(i, c83Var);
        return c83Var;
    }

    @Override
    public final synchronized bx6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.g();
    }

    @Override
    public final void m(s8c s8cVar) {
        this.G = s8cVar;
        Looper myLooper = Looper.myLooper();
        nl8 nl8Var = this.g;
        nl8Var.getClass();
        qt3 qt3Var = this.m;
        qt3Var.s(myLooper, nl8Var);
        qt3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new n17("DashMediaSource");
        this.I = gic.q(null);
        D();
    }

    @Override
    public final void o(tx6 tx6Var) {
        c83 c83Var = (c83) tx6Var;
        ll8 ll8Var = c83Var.y;
        ll8Var.r = true;
        ll8Var.d.removeCallbacksAndMessages(null);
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
        n17 n17Var = this.F;
        if (n17Var != null) {
            n17Var.h0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = is5.u(new wf6(this.D));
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
        gea geaVar = this.o;
        ((HashMap) geaVar.a).clear();
        ((HashMap) geaVar.b).clear();
        ((HashMap) geaVar.c).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(bx6 bx6Var) {
        this.R = bx6Var;
        this.S = bx6Var.c;
    }

    public final synchronized vw6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        n17 n17Var = this.F;
        e83 e83Var = new e83(this);
        synchronized (pod.b) {
            z = pod.c;
        }
        if (z) {
            e83Var.a();
            return;
        }
        if (n17Var == null) {
            n17Var = new n17("SntpClient");
        }
        n17Var.y0(new jj5((byte) 26), new u59(e83Var, (byte) 11), 1);
    }

    public final void x(h38 h38Var, long j, long j2) {
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.n.getClass();
        this.r.o(ie6Var, h38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        amd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h83.z(boolean):void");
    }
}
