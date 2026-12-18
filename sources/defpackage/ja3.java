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
public final class ja3 extends ni0 {
    public final HashMap A;
    public uz5 B;
    public wn6 C;
    public final Uri D;
    public ib3 E;
    public p97 F;
    public olc G;
    public IOException H;
    public Handler I;
    public aa3 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public g57 R;
    public a57 S;
    public final boolean i;
    public final gb3 j;
    public final o97 k;
    public final en2 l;
    public final dx3 m;
    public final ewe n;
    public final zpa o;
    public final short p;
    public final int q;
    public final lq r;
    public final nd8 s;
    public final uu6 t;
    public final Object u;
    public final SparseArray v;
    public final fa3 w;
    public final fa3 x;
    public final ha5 y;
    public final qm6 z;

    static {
        h57.a("media3.exoplayer.dash");
    }

    public ja3(g57 g57Var, gb3 gb3Var, nd8 nd8Var, o97 o97Var, en2 en2Var, dx3 dx3Var, ewe eweVar, long j, long j2) {
        this.R = g57Var;
        this.S = g57Var.c;
        Uri uri = g57Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = gb3Var;
        this.s = nd8Var;
        this.k = o97Var;
        this.m = dx3Var;
        this.n = eweVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = en2Var;
        this.o = new zpa((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = uz5.u(new wn6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new ha5(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new uu6(this);
        this.z = new sud(this, (byte) 24);
        this.w = new Runnable(this) {
            public final ja3 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ja3 ja3Var = this.b;
                switch (b) {
                    case 0:
                        ja3Var.D();
                        return;
                    default:
                        try {
                            ja3Var.z(false);
                            return;
                        } catch (Exception e) {
                            ja3Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final ja3 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ja3 ja3Var = this.b;
                switch (b) {
                    case 0:
                        ja3Var.D();
                        return;
                    default:
                        try {
                            ja3Var.z(false);
                            return;
                        } catch (Exception e) {
                            ja3Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(em8 em8Var) {
        List list = em8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(pa5 pa5Var, nd8 nd8Var) {
        ib3 ib3Var = this.E;
        Uri parse = Uri.parse(pa5Var.c);
        Map map = Collections.EMPTY_MAP;
        nif.l(parse, "The uri must be set.");
        this.F.A0(new od8(ib3Var, new ob3(parse, 1, null, map, 0L, -1L, null, 1), 5, nd8Var), new ga3(this), 1);
    }

    public final wn6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        wn6 wn6Var = this.C;
        if (wn6Var != null && !hashMap.containsKey(wn6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                wn6 wn6Var2 = (wn6) this.B.get(i);
                if (wn6Var2.b.equals(this.C.b)) {
                    this.C = wn6Var2;
                    return wn6Var2;
                }
            }
        }
        wn6 wn6Var3 = (wn6) this.B.get(0);
        wn6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            wn6 wn6Var4 = (wn6) this.B.get(i2);
            Long l = (Long) hashMap.get(wn6Var4.b);
            if (l == null) {
                this.C = wn6Var4;
                return wn6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                wn6Var3 = wn6Var4;
            }
        }
        this.C = wn6Var3;
        return wn6Var3;
    }

    public final synchronized void C(a57 a57Var) {
        this.S = a57Var;
    }

    public final void D() {
        wn6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.Y()) {
            return;
        }
        if (this.F.c0()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        nif.l(uri, "The uri must be set.");
        od8 od8Var = new od8(this.E, new ob3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        uu6 uu6Var = this.t;
        this.n.getClass();
        this.F.A0(od8Var, uu6Var, 3);
    }

    @Override
    public final boolean a(g57 g57Var) {
        b57 b57Var = i().b;
        b57Var.getClass();
        b57 b57Var2 = g57Var.b;
        if (b57Var2 != null && b57Var2.a.equals(b57Var.a) && b57Var2.e.equals(b57Var.e) && Objects.equals(b57Var2.c, b57Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final x57 c(sb7 sb7Var, re3 re3Var, long j) {
        int intValue = ((Integer) sb7Var.a).intValue() - this.Q;
        lq b = b(sb7Var);
        ax3 ax3Var = new ax3(this.d.c, 0, sb7Var);
        int i = this.Q + intValue;
        aa3 aa3Var = this.J;
        olc olcVar = this.G;
        long j2 = this.N;
        wv8 wv8Var = this.g;
        wv8Var.getClass();
        ea3 ea3Var = new ea3(i, aa3Var, this.o, intValue, this.k, olcVar, this.m, ax3Var, this.n, b, j2, this.z, re3Var, this.l, this.y, wv8Var);
        this.v.put(i, ea3Var);
        return ea3Var;
    }

    @Override
    public final synchronized g57 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.g();
    }

    @Override
    public final void m(olc olcVar) {
        this.G = olcVar;
        Looper myLooper = Looper.myLooper();
        wv8 wv8Var = this.g;
        wv8Var.getClass();
        dx3 dx3Var = this.m;
        dx3Var.i0(myLooper, wv8Var);
        dx3Var.d();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new p97("DashMediaSource");
        this.I = ovc.r(null);
        D();
    }

    @Override
    public final void o(x57 x57Var) {
        ea3 ea3Var = (ea3) x57Var;
        uv8 uv8Var = ea3Var.y;
        uv8Var.r = true;
        uv8Var.d.removeCallbacksAndMessages(null);
        for (jl2 jl2Var : ea3Var.L) {
            jl2Var.E(ea3Var);
        }
        ea3Var.K = null;
        this.v.remove(ea3Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        p97 p97Var = this.F;
        if (p97Var != null) {
            p97Var.i0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = uz5.u(new wn6(this.D));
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
        zpa zpaVar = this.o;
        ((HashMap) zpaVar.b).clear();
        ((HashMap) zpaVar.c).clear();
        ((HashMap) zpaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(g57 g57Var) {
        this.R = g57Var;
        this.S = g57Var.c;
    }

    public final synchronized a57 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        p97 p97Var = this.F;
        ga3 ga3Var = new ga3(this);
        synchronized (i3e.b) {
            z = i3e.c;
        }
        if (z) {
            ga3Var.a();
            return;
        }
        if (p97Var == null) {
            p97Var = new p97("SntpClient");
        }
        p97Var.A0(new en2((byte) 27), new pf9(ga3Var, (byte) 12), 1);
    }

    public final void x(od8 od8Var, long j, long j2) {
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.n.getClass();
        this.r.p(im6Var, od8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        v0e.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja3.z(boolean):void");
    }
}
