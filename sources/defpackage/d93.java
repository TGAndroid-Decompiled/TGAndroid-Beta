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
    public wu5 B;
    public ni6 C;
    public final Uri D;
    public ca3 E;
    public s37 F;
    public ucc G;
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
    public hz6 R;
    public bz6 S;
    public final boolean i;
    public final aa3 j;
    public final vj2 k;
    public final en7 l;
    public final mu3 m;
    public final ohf n;
    public final wha o;
    public final short p;
    public final int q;
    public final kq r;
    public final t68 s;
    public final pv2 t;
    public final Object u;
    public final SparseArray v;
    public final z83 w;
    public final z83 x;
    public final vv9 y;
    public final hh6 z;

    static {
        iz6.a("media3.exoplayer.dash");
    }

    public d93(hz6 hz6Var, aa3 aa3Var, t68 t68Var, vj2 vj2Var, en7 en7Var, mu3 mu3Var, ohf ohfVar, long j, long j2) {
        this.R = hz6Var;
        this.S = hz6Var.c;
        Uri uri = hz6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = aa3Var;
        this.s = t68Var;
        this.k = vj2Var;
        this.m = mu3Var;
        this.n = ohfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = en7Var;
        this.o = new wha((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = wu5.u(new ni6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new vv9(this, (byte) 28);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new pv2(this);
        this.z = new ui9(this);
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

    public static boolean v(if8 if8Var) {
        List list = if8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, t68 t68Var) {
        ca3 ca3Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        a7f.l(parse, "The uri must be set.");
        this.F.s0(new u68(ca3Var, new ia3(parse, 1, null, map, 0L, -1L, null, 1), 5, t68Var), new a93(this), 1);
    }

    public final ni6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        ni6 ni6Var = this.C;
        if (ni6Var != null && !hashMap.containsKey(ni6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                ni6 ni6Var2 = (ni6) this.B.get(i);
                if (ni6Var2.b.equals(this.C.b)) {
                    this.C = ni6Var2;
                    return ni6Var2;
                }
            }
        }
        ni6 ni6Var3 = (ni6) this.B.get(0);
        ni6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            ni6 ni6Var4 = (ni6) this.B.get(i2);
            Long l = (Long) hashMap.get(ni6Var4.b);
            if (l == null) {
                this.C = ni6Var4;
                return ni6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                ni6Var3 = ni6Var4;
            }
        }
        this.C = ni6Var3;
        return ni6Var3;
    }

    public final synchronized void C(bz6 bz6Var) {
        this.S = bz6Var;
    }

    public final void D() {
        ni6 B;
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
        a7f.l(uri, "The uri must be set.");
        u68 u68Var = new u68(this.E, new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        pv2 pv2Var = this.t;
        this.n.getClass();
        this.F.s0(u68Var, pv2Var, 3);
    }

    @Override
    public final boolean a(hz6 hz6Var) {
        cz6 cz6Var = i().b;
        cz6Var.getClass();
        cz6 cz6Var2 = hz6Var.b;
        if (cz6Var2 != null && cz6Var2.a.equals(cz6Var.a) && cz6Var2.e.equals(cz6Var.e) && Objects.equals(cz6Var2.c, cz6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final zz6 c(w57 w57Var, s37 s37Var, long j) {
        int intValue = ((Integer) w57Var.a).intValue() - this.Q;
        kq b = b(w57Var);
        ju3 ju3Var = new ju3(this.d.c, 0, w57Var);
        int i = this.Q + intValue;
        u83 u83Var = this.J;
        ucc uccVar = this.G;
        long j2 = this.N;
        zo8 zo8Var = this.g;
        zo8Var.getClass();
        y83 y83Var = new y83(i, u83Var, this.o, intValue, this.k, uccVar, this.m, ju3Var, this.n, b, j2, this.z, s37Var, this.l, this.y, zo8Var);
        this.v.put(i, y83Var);
        return y83Var;
    }

    @Override
    public final synchronized hz6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.b();
    }

    @Override
    public final void m(ucc uccVar) {
        this.G = uccVar;
        Looper myLooper = Looper.myLooper();
        zo8 zo8Var = this.g;
        zo8Var.getClass();
        mu3 mu3Var = this.m;
        mu3Var.n(myLooper, zo8Var);
        mu3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new s37("DashMediaSource");
        this.I = gmc.q(null);
        D();
    }

    @Override
    public final void o(zz6 zz6Var) {
        y83 y83Var = (y83) zz6Var;
        xo8 xo8Var = y83Var.y;
        xo8Var.r = true;
        xo8Var.d.removeCallbacksAndMessages(null);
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
        s37 s37Var = this.F;
        if (s37Var != null) {
            s37Var.d0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = wu5.u(new ni6(this.D));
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
        wha whaVar = this.o;
        ((HashMap) whaVar.b).clear();
        ((HashMap) whaVar.c).clear();
        ((HashMap) whaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(hz6 hz6Var) {
        this.R = hz6Var;
        this.S = hz6Var.c;
    }

    public final synchronized bz6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        s37 s37Var = this.F;
        a93 a93Var = new a93(this);
        synchronized (nsd.b) {
            z = nsd.c;
        }
        if (z) {
            a93Var.a();
            return;
        }
        if (s37Var == null) {
            s37Var = new s37("SntpClient");
        }
        s37Var.s0(new xl5((byte) 26), new o89(a93Var, (byte) 12), 1);
    }

    public final void x(u68 u68Var, long j, long j2) {
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        this.n.getClass();
        this.r.o(zg6Var, u68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        zpd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d93.z(boolean):void");
    }
}
