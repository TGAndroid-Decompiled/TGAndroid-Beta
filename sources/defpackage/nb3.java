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
public final class nb3 extends nj0 {
    public final HashMap A;
    public b16 B;
    public fp6 C;
    public final Uri D;
    public mc3 E;
    public bb7 F;
    public snc G;
    public IOException H;
    public Handler I;
    public eb3 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public s67 R;
    public m67 S;
    public final boolean i;
    public final kc3 j;
    public final bm2 k;
    public final ho2 l;
    public final ly3 m;
    public final sye n;
    public final qra o;
    public final short p;
    public final int q;
    public final lr r;
    public final cf8 s;
    public final ew6 t;
    public final Object u;
    public final SparseArray v;
    public final jb3 w;
    public final jb3 x;
    public final qb5 y;
    public final zn6 z;

    static {
        t67.a("media3.exoplayer.dash");
    }

    public nb3(s67 s67Var, kc3 kc3Var, cf8 cf8Var, bm2 bm2Var, ho2 ho2Var, ly3 ly3Var, sye syeVar, long j, long j2) {
        this.R = s67Var;
        this.S = s67Var.c;
        Uri uri = s67Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = kc3Var;
        this.s = cf8Var;
        this.k = bm2Var;
        this.m = ly3Var;
        this.n = syeVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = ho2Var;
        this.o = new qra((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = b16.u(new fp6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new qb5(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new ew6(this);
        this.z = new fxd(this, (byte) 24);
        this.w = new Runnable(this) {
            public final nb3 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                nb3 nb3Var = this.b;
                switch (b) {
                    case 0:
                        nb3Var.D();
                        return;
                    default:
                        try {
                            nb3Var.z(false);
                            return;
                        } catch (Exception e) {
                            nb3Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final nb3 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                nb3 nb3Var = this.b;
                switch (b) {
                    case 0:
                        nb3Var.D();
                        return;
                    default:
                        try {
                            nb3Var.z(false);
                            return;
                        } catch (Exception e) {
                            nb3Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(qn8 qn8Var) {
        List list = qn8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(z53 z53Var, cf8 cf8Var) {
        mc3 mc3Var = this.E;
        Uri parse = Uri.parse(z53Var.c);
        Map map = Collections.EMPTY_MAP;
        alf.l(parse, "The uri must be set.");
        this.F.C0(new df8(mc3Var, new sc3(parse, 1, null, map, 0L, -1L, null, 1), 5, cf8Var), new kb3(this), 1);
    }

    public final fp6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        fp6 fp6Var = this.C;
        if (fp6Var != null && !hashMap.containsKey(fp6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                fp6 fp6Var2 = (fp6) this.B.get(i);
                if (fp6Var2.b.equals(this.C.b)) {
                    this.C = fp6Var2;
                    return fp6Var2;
                }
            }
        }
        fp6 fp6Var3 = (fp6) this.B.get(0);
        fp6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            fp6 fp6Var4 = (fp6) this.B.get(i2);
            Long l = (Long) hashMap.get(fp6Var4.b);
            if (l == null) {
                this.C = fp6Var4;
                return fp6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                fp6Var3 = fp6Var4;
            }
        }
        this.C = fp6Var3;
        return fp6Var3;
    }

    public final synchronized void C(m67 m67Var) {
        this.S = m67Var;
    }

    public final void D() {
        fp6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.Y()) {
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
        alf.l(uri, "The uri must be set.");
        df8 df8Var = new df8(this.E, new sc3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        ew6 ew6Var = this.t;
        this.n.getClass();
        this.F.C0(df8Var, ew6Var, 3);
    }

    @Override
    public final boolean a(s67 s67Var) {
        n67 n67Var = i().b;
        n67Var.getClass();
        n67 n67Var2 = s67Var.b;
        if (n67Var2 != null && n67Var2.a.equals(n67Var.a) && n67Var2.e.equals(n67Var.e) && Objects.equals(n67Var2.c, n67Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final j77 c(fd7 fd7Var, b73 b73Var, long j) {
        int intValue = ((Integer) fd7Var.a).intValue() - this.Q;
        lr b = b(fd7Var);
        iy3 iy3Var = new iy3(this.d.c, 0, fd7Var);
        int i = this.Q + intValue;
        eb3 eb3Var = this.J;
        snc sncVar = this.G;
        long j2 = this.N;
        jx8 jx8Var = this.g;
        jx8Var.getClass();
        ib3 ib3Var = new ib3(i, eb3Var, this.o, intValue, this.k, sncVar, this.m, iy3Var, this.n, b, j2, this.z, b73Var, this.l, this.y, jx8Var);
        this.v.put(i, ib3Var);
        return ib3Var;
    }

    @Override
    public final synchronized s67 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.g();
    }

    @Override
    public final void m(snc sncVar) {
        this.G = sncVar;
        Looper myLooper = Looper.myLooper();
        jx8 jx8Var = this.g;
        jx8Var.getClass();
        ly3 ly3Var = this.m;
        ly3Var.h0(myLooper, jx8Var);
        ly3Var.d();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new bb7("DashMediaSource");
        this.I = ayc.r(null);
        D();
    }

    @Override
    public final void o(j77 j77Var) {
        ib3 ib3Var = (ib3) j77Var;
        hx8 hx8Var = ib3Var.y;
        hx8Var.r = true;
        hx8Var.d.removeCallbacksAndMessages(null);
        for (mm2 mm2Var : ib3Var.L) {
            mm2Var.E(ib3Var);
        }
        ib3Var.K = null;
        this.v.remove(ib3Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        bb7 bb7Var = this.F;
        if (bb7Var != null) {
            bb7Var.l0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = b16.u(new fp6(this.D));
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
        qra qraVar = this.o;
        ((HashMap) qraVar.b).clear();
        ((HashMap) qraVar.c).clear();
        ((HashMap) qraVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(s67 s67Var) {
        this.R = s67Var;
        this.S = s67Var.c;
    }

    public final synchronized m67 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        bb7 bb7Var = this.F;
        kb3 kb3Var = new kb3(this);
        synchronized (x5e.b) {
            z = x5e.c;
        }
        if (z) {
            kb3Var.a();
            return;
        }
        if (bb7Var == null) {
            bb7Var = new bb7("SntpClient");
        }
        bb7Var.C0(new ho2((byte) 27), new zp8(kb3Var, (byte) 21), 1);
    }

    public final void x(df8 df8Var, long j, long j2) {
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.n.getClass();
        this.r.p(rn6Var, df8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        j3e.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb3.z(boolean):void");
    }
}
