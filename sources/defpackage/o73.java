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
public final class o73 extends ch0 {
    public final HashMap A;
    public pr5 B;
    public df6 C;
    public final Uri D;
    public n83 E;
    public v07 F;
    public y7c G;
    public IOException H;
    public Handler I;
    public f73 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public jw6 R;
    public dw6 S;
    public final boolean i;
    public final l83 j;
    public final ni2 k;
    public final dk7 l;
    public final xs3 m;
    public final qcf n;
    public final rda o;
    public final short p;
    public final int q;
    public final jp r;
    public final q28 s;
    public final tr9 t;
    public final Object u;
    public final SparseArray v;
    public final k73 w;
    public final k73 x;
    public final red y;
    public final xd6 z;

    static {
        kw6.a("media3.exoplayer.dash");
    }

    public o73(jw6 jw6Var, l83 l83Var, q28 q28Var, ni2 ni2Var, dk7 dk7Var, xs3 xs3Var, qcf qcfVar, long j, long j2) {
        this.R = jw6Var;
        this.S = jw6Var.c;
        Uri uri = jw6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = l83Var;
        this.s = q28Var;
        this.k = ni2Var;
        this.m = xs3Var;
        this.n = qcfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = dk7Var;
        this.o = new rda((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = pr5.u(new df6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new red(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new tr9(this, (byte) 26);
        this.z = new m25(this);
        this.w = new Runnable(this) {
            public final o73 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                o73 o73Var = this.b;
                switch (b) {
                    case 0:
                        o73Var.D();
                        return;
                    default:
                        try {
                            o73Var.z(false);
                            return;
                        } catch (Exception e) {
                            o73Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final o73 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                o73 o73Var = this.b;
                switch (b) {
                    case 0:
                        o73Var.D();
                        return;
                    default:
                        try {
                            o73Var.z(false);
                            return;
                        } catch (Exception e) {
                            o73Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(eb8 eb8Var) {
        List list = eb8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ea) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(d23 d23Var, q28 q28Var) {
        n83 n83Var = this.E;
        Uri parse = Uri.parse(d23Var.c);
        Map map = Collections.EMPTY_MAP;
        x1f.l(parse, "The uri must be set.");
        this.F.x0(new r28(n83Var, new t83(parse, 1, null, map, 0L, -1L, null, 1), 5, q28Var), new l73(this), 1);
    }

    public final df6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        df6 df6Var = this.C;
        if (df6Var != null && !hashMap.containsKey(df6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                df6 df6Var2 = (df6) this.B.get(i);
                if (df6Var2.b.equals(this.C.b)) {
                    this.C = df6Var2;
                    return df6Var2;
                }
            }
        }
        df6 df6Var3 = (df6) this.B.get(0);
        df6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            df6 df6Var4 = (df6) this.B.get(i2);
            Long l = (Long) hashMap.get(df6Var4.b);
            if (l == null) {
                this.C = df6Var4;
                return df6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                df6Var3 = df6Var4;
            }
        }
        this.C = df6Var3;
        return df6Var3;
    }

    public final synchronized void C(dw6 dw6Var) {
        this.S = dw6Var;
    }

    public final void D() {
        df6 B;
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
        x1f.l(uri, "The uri must be set.");
        r28 r28Var = new r28(this.E, new t83(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        tr9 tr9Var = this.t;
        this.n.getClass();
        this.F.x0(r28Var, tr9Var, 3);
    }

    @Override
    public final boolean a(jw6 jw6Var) {
        ew6 ew6Var = i().b;
        ew6Var.getClass();
        ew6 ew6Var2 = jw6Var.b;
        if (ew6Var2 != null && ew6Var2.a.equals(ew6Var.a) && ew6Var2.e.equals(ew6Var.e) && Objects.equals(ew6Var2.c, ew6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final cx6 c(z27 z27Var, v07 v07Var, long j) {
        int intValue = ((Integer) z27Var.a).intValue() - this.Q;
        jp b = b(z27Var);
        us3 us3Var = new us3(this.d.c, 0, z27Var);
        int i = this.Q + intValue;
        f73 f73Var = this.J;
        y7c y7cVar = this.G;
        long j2 = this.N;
        wk8 wk8Var = this.g;
        wk8Var.getClass();
        j73 j73Var = new j73(i, f73Var, this.o, intValue, this.k, y7cVar, this.m, us3Var, this.n, b, j2, this.z, v07Var, this.l, this.y, wk8Var);
        this.v.put(i, j73Var);
        return j73Var;
    }

    @Override
    public final synchronized jw6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.g();
    }

    @Override
    public final void m(y7c y7cVar) {
        this.G = y7cVar;
        Looper myLooper = Looper.myLooper();
        wk8 wk8Var = this.g;
        wk8Var.getClass();
        xs3 xs3Var = this.m;
        xs3Var.w(myLooper, wk8Var);
        xs3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new v07("DashMediaSource");
        this.I = jhc.q(null);
        D();
    }

    @Override
    public final void o(cx6 cx6Var) {
        j73 j73Var = (j73) cx6Var;
        uk8 uk8Var = j73Var.y;
        uk8Var.r = true;
        uk8Var.d.removeCallbacksAndMessages(null);
        for (yi2 yi2Var : j73Var.I) {
            yi2Var.C(j73Var);
        }
        j73Var.H = null;
        this.v.remove(j73Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        v07 v07Var = this.F;
        if (v07Var != null) {
            v07Var.g0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = pr5.u(new df6(this.D));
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
        rda rdaVar = this.o;
        ((HashMap) rdaVar.a).clear();
        ((HashMap) rdaVar.b).clear();
        ((HashMap) rdaVar.c).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(jw6 jw6Var) {
        this.R = jw6Var;
        this.S = jw6Var.c;
    }

    public final synchronized dw6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        v07 v07Var = this.F;
        l73 l73Var = new l73(this);
        synchronized (pnd.b) {
            z = pnd.c;
        }
        if (z) {
            l73Var.a();
            return;
        }
        if (v07Var == null) {
            v07Var = new v07("SntpClient");
        }
        v07Var.x0(new qi5((byte) 26), new qu8(l73Var, (byte) 14), 1);
    }

    public final void x(r28 r28Var, long j, long j2) {
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.n.getClass();
        this.r.o(pd6Var, r28Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        ald.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o73.z(boolean):void");
    }
}
