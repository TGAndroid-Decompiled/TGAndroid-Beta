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
public final class m83 extends uh0 {
    public final HashMap A;
    public ys5 B;
    public ng6 C;
    public final Uri D;
    public l93 E;
    public f27 F;
    public nac G;
    public IOException H;
    public Handler I;
    public d83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public tx6 R;
    public nx6 S;
    public final boolean i;
    public final j93 j;
    public final fj2 k;
    public final ol7 l;
    public final wt3 m;
    public final lff n;
    public final zfa o;
    public final short p;
    public final int q;
    public final cq r;
    public final v48 s;
    public final mhd t;
    public final Object u;
    public final SparseArray v;
    public final i83 w;
    public final i83 x;
    public final in6 y;
    public final hf6 z;

    static {
        ux6.a("media3.exoplayer.dash");
    }

    public m83(tx6 tx6Var, j93 j93Var, v48 v48Var, fj2 fj2Var, ol7 ol7Var, wt3 wt3Var, lff lffVar, long j, long j2) {
        this.R = tx6Var;
        this.S = tx6Var.c;
        Uri uri = tx6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = j93Var;
        this.s = v48Var;
        this.k = fj2Var;
        this.m = wt3Var;
        this.n = lffVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = ol7Var;
        this.o = new zfa((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = ys5.u(new ng6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new in6(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new mhd(this);
        this.z = new bu9(this, (byte) 19);
        this.w = new Runnable(this) {
            public final m83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                m83 m83Var = this.b;
                switch (b) {
                    case 0:
                        m83Var.D();
                        return;
                    default:
                        try {
                            m83Var.z(false);
                            return;
                        } catch (Exception e) {
                            m83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final m83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                m83 m83Var = this.b;
                switch (b) {
                    case 0:
                        m83Var.D();
                        return;
                    default:
                        try {
                            m83Var.z(false);
                            return;
                        } catch (Exception e) {
                            m83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(kd8 kd8Var) {
        List list = kd8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ha) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, v48 v48Var) {
        l93 l93Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        u4f.l(parse, "The uri must be set.");
        this.F.w0(new w48(l93Var, new r93(parse, 1, null, map, 0L, -1L, null, 1), 5, v48Var), new j83(this), 1);
    }

    public final ng6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        ng6 ng6Var = this.C;
        if (ng6Var != null && !hashMap.containsKey(ng6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                ng6 ng6Var2 = (ng6) this.B.get(i);
                if (ng6Var2.b.equals(this.C.b)) {
                    this.C = ng6Var2;
                    return ng6Var2;
                }
            }
        }
        ng6 ng6Var3 = (ng6) this.B.get(0);
        ng6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            ng6 ng6Var4 = (ng6) this.B.get(i2);
            Long l = (Long) hashMap.get(ng6Var4.b);
            if (l == null) {
                this.C = ng6Var4;
                return ng6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                ng6Var3 = ng6Var4;
            }
        }
        this.C = ng6Var3;
        return ng6Var3;
    }

    public final synchronized void C(nx6 nx6Var) {
        this.S = nx6Var;
    }

    public final void D() {
        ng6 B;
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
        u4f.l(uri, "The uri must be set.");
        w48 w48Var = new w48(this.E, new r93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        mhd mhdVar = this.t;
        this.n.getClass();
        this.F.w0(w48Var, mhdVar, 3);
    }

    @Override
    public final boolean a(tx6 tx6Var) {
        ox6 ox6Var = i().b;
        ox6Var.getClass();
        ox6 ox6Var2 = tx6Var.b;
        if (ox6Var2 != null && ox6Var2.a.equals(ox6Var.a) && ox6Var2.e.equals(ox6Var.e) && Objects.equals(ox6Var2.c, ox6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final ly6 c(j47 j47Var, f27 f27Var, long j) {
        int intValue = ((Integer) j47Var.a).intValue() - this.Q;
        cq b = b(j47Var);
        tt3 tt3Var = new tt3(this.d.c, 0, j47Var);
        int i = this.Q + intValue;
        d83 d83Var = this.J;
        nac nacVar = this.G;
        long j2 = this.N;
        cn8 cn8Var = this.g;
        cn8Var.getClass();
        h83 h83Var = new h83(i, d83Var, this.o, intValue, this.k, nacVar, this.m, tt3Var, this.n, b, j2, this.z, f27Var, this.l, this.y, cn8Var);
        this.v.put(i, h83Var);
        return h83Var;
    }

    @Override
    public final synchronized tx6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.f();
    }

    @Override
    public final void m(nac nacVar) {
        this.G = nacVar;
        Looper myLooper = Looper.myLooper();
        cn8 cn8Var = this.g;
        cn8Var.getClass();
        wt3 wt3Var = this.m;
        wt3Var.r(myLooper, cn8Var);
        wt3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new f27("DashMediaSource");
        this.I = dkc.q(null);
        D();
    }

    @Override
    public final void o(ly6 ly6Var) {
        h83 h83Var = (h83) ly6Var;
        an8 an8Var = h83Var.y;
        an8Var.r = true;
        an8Var.d.removeCallbacksAndMessages(null);
        for (qj2 qj2Var : h83Var.I) {
            qj2Var.C(h83Var);
        }
        h83Var.H = null;
        this.v.remove(h83Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        f27 f27Var = this.F;
        if (f27Var != null) {
            f27Var.f0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = ys5.u(new ng6(this.D));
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
        zfa zfaVar = this.o;
        ((HashMap) zfaVar.a).clear();
        ((HashMap) zfaVar.b).clear();
        ((HashMap) zfaVar.c).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(tx6 tx6Var) {
        this.R = tx6Var;
        this.S = tx6Var.c;
    }

    public final synchronized nx6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        f27 f27Var = this.F;
        j83 j83Var = new j83(this);
        synchronized (jqd.b) {
            z = jqd.c;
        }
        if (z) {
            j83Var.a();
            return;
        }
        if (f27Var == null) {
            f27Var = new f27("SntpClient");
        }
        f27Var.w0(new zj5((byte) 26), new he9(j83Var, (byte) 11), 1);
    }

    public final void x(w48 w48Var, long j, long j2) {
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.n.getClass();
        this.r.o(ze6Var, w48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        vnd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m83.z(boolean):void");
    }
}
