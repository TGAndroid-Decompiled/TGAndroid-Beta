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
public final class lb3 extends nj0 {
    public final HashMap A;
    public x06 B;
    public cp6 C;
    public final Uri D;
    public kc3 E;
    public ma7 F;
    public kmc G;
    public IOException H;
    public Handler I;
    public cb3 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public d67 R;
    public x57 S;
    public final boolean i;
    public final ic3 j;
    public final zl2 k;
    public final fo2 l;
    public final jy3 m;
    public final jxe n;
    public final qqa o;
    public final short p;
    public final int q;
    public final lr r;
    public final ce8 s;
    public final bw6 t;
    public final Object u;
    public final SparseArray v;
    public final hb3 w;
    public final hb3 x;
    public final ob5 y;
    public final wn6 z;

    static {
        e67.a("media3.exoplayer.dash");
    }

    public lb3(d67 d67Var, ic3 ic3Var, ce8 ce8Var, zl2 zl2Var, fo2 fo2Var, jy3 jy3Var, jxe jxeVar, long j, long j2) {
        this.R = d67Var;
        this.S = d67Var.c;
        Uri uri = d67Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = ic3Var;
        this.s = ce8Var;
        this.k = zl2Var;
        this.m = jy3Var;
        this.n = jxeVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = fo2Var;
        this.o = new qqa((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = x06.u(new cp6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new ob5(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new bw6(this);
        this.z = new wvd(this, (byte) 24);
        this.w = new Runnable(this) {
            public final lb3 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                lb3 lb3Var = this.b;
                switch (b) {
                    case 0:
                        lb3Var.D();
                        return;
                    default:
                        try {
                            lb3Var.z(false);
                            return;
                        } catch (Exception e) {
                            lb3Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final lb3 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                lb3 lb3Var = this.b;
                switch (b) {
                    case 0:
                        lb3Var.D();
                        return;
                    default:
                        try {
                            lb3Var.z(false);
                            return;
                        } catch (Exception e) {
                            lb3Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(qm8 qm8Var) {
        List list = qm8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(x53 x53Var, ce8 ce8Var) {
        kc3 kc3Var = this.E;
        Uri parse = Uri.parse(x53Var.c);
        Map map = Collections.EMPTY_MAP;
        tjf.l(parse, "The uri must be set.");
        this.F.C0(new de8(kc3Var, new qc3(parse, 1, null, map, 0L, -1L, null, 1), 5, ce8Var), new ib3(this), 1);
    }

    public final cp6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        cp6 cp6Var = this.C;
        if (cp6Var != null && !hashMap.containsKey(cp6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                cp6 cp6Var2 = (cp6) this.B.get(i);
                if (cp6Var2.b.equals(this.C.b)) {
                    this.C = cp6Var2;
                    return cp6Var2;
                }
            }
        }
        cp6 cp6Var3 = (cp6) this.B.get(0);
        cp6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            cp6 cp6Var4 = (cp6) this.B.get(i2);
            Long l = (Long) hashMap.get(cp6Var4.b);
            if (l == null) {
                this.C = cp6Var4;
                return cp6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                cp6Var3 = cp6Var4;
            }
        }
        this.C = cp6Var3;
        return cp6Var3;
    }

    public final synchronized void C(x57 x57Var) {
        this.S = x57Var;
    }

    public final void D() {
        cp6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.Z()) {
            return;
        }
        if (this.F.d0()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        tjf.l(uri, "The uri must be set.");
        de8 de8Var = new de8(this.E, new qc3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        bw6 bw6Var = this.t;
        this.n.getClass();
        this.F.C0(de8Var, bw6Var, 3);
    }

    @Override
    public final boolean a(d67 d67Var) {
        y57 y57Var = i().b;
        y57Var.getClass();
        y57 y57Var2 = d67Var.b;
        if (y57Var2 != null && y57Var2.a.equals(y57Var.a) && y57Var2.e.equals(y57Var.e) && Objects.equals(y57Var2.c, y57Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final u67 c(qc7 qc7Var, z63 z63Var, long j) {
        int intValue = ((Integer) qc7Var.a).intValue() - this.Q;
        lr b = b(qc7Var);
        gy3 gy3Var = new gy3(this.d.c, 0, qc7Var);
        int i = this.Q + intValue;
        cb3 cb3Var = this.J;
        kmc kmcVar = this.G;
        long j2 = this.N;
        jw8 jw8Var = this.g;
        jw8Var.getClass();
        gb3 gb3Var = new gb3(i, cb3Var, this.o, intValue, this.k, kmcVar, this.m, gy3Var, this.n, b, j2, this.z, z63Var, this.l, this.y, jw8Var);
        this.v.put(i, gb3Var);
        return gb3Var;
    }

    @Override
    public final synchronized d67 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.g();
    }

    @Override
    public final void m(kmc kmcVar) {
        this.G = kmcVar;
        Looper myLooper = Looper.myLooper();
        jw8 jw8Var = this.g;
        jw8Var.getClass();
        jy3 jy3Var = this.m;
        jy3Var.g0(myLooper, jw8Var);
        jy3Var.d();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new ma7("DashMediaSource");
        this.I = swc.r(null);
        D();
    }

    @Override
    public final void o(u67 u67Var) {
        gb3 gb3Var = (gb3) u67Var;
        hw8 hw8Var = gb3Var.y;
        hw8Var.r = true;
        hw8Var.d.removeCallbacksAndMessages(null);
        for (km2 km2Var : gb3Var.L) {
            km2Var.E(gb3Var);
        }
        gb3Var.K = null;
        this.v.remove(gb3Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        ma7 ma7Var = this.F;
        if (ma7Var != null) {
            ma7Var.l0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = x06.u(new cp6(this.D));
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
        qqa qqaVar = this.o;
        ((HashMap) qqaVar.b).clear();
        ((HashMap) qqaVar.c).clear();
        ((HashMap) qqaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(d67 d67Var) {
        this.R = d67Var;
        this.S = d67Var.c;
    }

    public final synchronized x57 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        ma7 ma7Var = this.F;
        ib3 ib3Var = new ib3(this);
        synchronized (t4e.b) {
            z = t4e.c;
        }
        if (z) {
            ib3Var.a();
            return;
        }
        if (ma7Var == null) {
            ma7Var = new ma7("SntpClient");
        }
        ma7Var.C0(new fo2((byte) 27), new ap8(ib3Var, (byte) 21), 1);
    }

    public final void x(de8 de8Var, long j, long j2) {
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.n.getClass();
        this.r.p(on6Var, de8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        b2e.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb3.z(boolean):void");
    }
}
