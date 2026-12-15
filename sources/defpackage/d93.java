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
    public bv5 B;
    public si6 C;
    public final Uri D;
    public ca3 E;
    public y37 F;
    public fdc G;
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
    public nz6 R;
    public hz6 S;
    public final boolean i;
    public final aa3 j;
    public final vj2 k;
    public final kn7 l;
    public final pu3 m;
    public final cif n;
    public final cia o;
    public final short p;
    public final int q;
    public final kq r;
    public final z68 s;
    public final pv2 t;
    public final Object u;
    public final SparseArray v;
    public final z83 w;
    public final z83 x;
    public final bw9 y;
    public final mh6 z;

    static {
        oz6.a("media3.exoplayer.dash");
    }

    public d93(nz6 nz6Var, aa3 aa3Var, z68 z68Var, vj2 vj2Var, kn7 kn7Var, pu3 pu3Var, cif cifVar, long j, long j2) {
        this.R = nz6Var;
        this.S = nz6Var.c;
        Uri uri = nz6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = aa3Var;
        this.s = z68Var;
        this.k = vj2Var;
        this.m = pu3Var;
        this.n = cifVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = kn7Var;
        this.o = new cia((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = bv5.u(new si6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new bw9(this, (byte) 28);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new pv2(this);
        this.z = new aj9(this);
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

    public static boolean v(of8 of8Var) {
        List list = of8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, z68 z68Var) {
        ca3 ca3Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        o7f.l(parse, "The uri must be set.");
        this.F.s0(new a78(ca3Var, new ia3(parse, 1, null, map, 0L, -1L, null, 1), 5, z68Var), new a93(this), 1);
    }

    public final si6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        si6 si6Var = this.C;
        if (si6Var != null && !hashMap.containsKey(si6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                si6 si6Var2 = (si6) this.B.get(i);
                if (si6Var2.b.equals(this.C.b)) {
                    this.C = si6Var2;
                    return si6Var2;
                }
            }
        }
        si6 si6Var3 = (si6) this.B.get(0);
        si6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            si6 si6Var4 = (si6) this.B.get(i2);
            Long l = (Long) hashMap.get(si6Var4.b);
            if (l == null) {
                this.C = si6Var4;
                return si6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                si6Var3 = si6Var4;
            }
        }
        this.C = si6Var3;
        return si6Var3;
    }

    public final synchronized void C(hz6 hz6Var) {
        this.S = hz6Var;
    }

    public final void D() {
        si6 B;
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
        o7f.l(uri, "The uri must be set.");
        a78 a78Var = new a78(this.E, new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        pv2 pv2Var = this.t;
        this.n.getClass();
        this.F.s0(a78Var, pv2Var, 3);
    }

    @Override
    public final boolean a(nz6 nz6Var) {
        iz6 iz6Var = i().b;
        iz6Var.getClass();
        iz6 iz6Var2 = nz6Var.b;
        if (iz6Var2 != null && iz6Var2.a.equals(iz6Var.a) && iz6Var2.e.equals(iz6Var.e) && Objects.equals(iz6Var2.c, iz6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final f07 c(c67 c67Var, y37 y37Var, long j) {
        int intValue = ((Integer) c67Var.a).intValue() - this.Q;
        kq b = b(c67Var);
        mu3 mu3Var = new mu3(this.d.c, 0, c67Var);
        int i = this.Q + intValue;
        u83 u83Var = this.J;
        fdc fdcVar = this.G;
        long j2 = this.N;
        fp8 fp8Var = this.g;
        fp8Var.getClass();
        y83 y83Var = new y83(i, u83Var, this.o, intValue, this.k, fdcVar, this.m, mu3Var, this.n, b, j2, this.z, y37Var, this.l, this.y, fp8Var);
        this.v.put(i, y83Var);
        return y83Var;
    }

    @Override
    public final synchronized nz6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.b();
    }

    @Override
    public final void m(fdc fdcVar) {
        this.G = fdcVar;
        Looper myLooper = Looper.myLooper();
        fp8 fp8Var = this.g;
        fp8Var.getClass();
        pu3 pu3Var = this.m;
        pu3Var.n(myLooper, fp8Var);
        pu3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new y37("DashMediaSource");
        this.I = smc.q(null);
        D();
    }

    @Override
    public final void o(f07 f07Var) {
        y83 y83Var = (y83) f07Var;
        dp8 dp8Var = y83Var.y;
        dp8Var.r = true;
        dp8Var.d.removeCallbacksAndMessages(null);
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
        y37 y37Var = this.F;
        if (y37Var != null) {
            y37Var.d0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = bv5.u(new si6(this.D));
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
        cia ciaVar = this.o;
        ((HashMap) ciaVar.b).clear();
        ((HashMap) ciaVar.c).clear();
        ((HashMap) ciaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(nz6 nz6Var) {
        this.R = nz6Var;
        this.S = nz6Var.c;
    }

    public final synchronized hz6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        y37 y37Var = this.F;
        a93 a93Var = new a93(this);
        synchronized (btd.b) {
            z = btd.c;
        }
        if (z) {
            a93Var.a();
            return;
        }
        if (y37Var == null) {
            y37Var = new y37("SntpClient");
        }
        y37Var.s0(new cm5((byte) 26), new u89(a93Var, (byte) 12), 1);
    }

    public final void x(a78 a78Var, long j, long j2) {
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.n.getClass();
        this.r.o(eh6Var, a78Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        nqd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d93.z(boolean):void");
    }
}
