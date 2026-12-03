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
public final class i83 extends qh0 {
    public final HashMap A;
    public ks5 B;
    public yf6 C;
    public final Uri D;
    public h93 E;
    public p17 F;
    public t8c G;
    public IOException H;
    public Handler I;
    public z73 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public dx6 R;
    public xw6 S;
    public final boolean i;
    public final f93 j;
    public final bj2 k;
    public final xk7 l;
    public final rt3 m;
    public final qdf n;
    public final hea o;
    public final short p;
    public final int q;
    public final xp r;
    public final h38 s;
    public final ls9 t;
    public final Object u;
    public final SparseArray v;
    public final e83 w;
    public final e83 x;
    public final rfd y;
    public final se6 z;

    static {
        ex6.a("media3.exoplayer.dash");
    }

    public i83(dx6 dx6Var, f93 f93Var, h38 h38Var, bj2 bj2Var, xk7 xk7Var, rt3 rt3Var, qdf qdfVar, long j, long j2) {
        this.R = dx6Var;
        this.S = dx6Var.c;
        Uri uri = dx6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = f93Var;
        this.s = h38Var;
        this.k = bj2Var;
        this.m = rt3Var;
        this.n = qdfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = xk7Var;
        this.o = new hea((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = ks5.u(new yf6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new rfd(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new ls9(this, (byte) 25);
        this.z = new vu2(this);
        this.w = new Runnable(this) {
            public final i83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                i83 i83Var = this.b;
                switch (b) {
                    case 0:
                        i83Var.D();
                        return;
                    default:
                        try {
                            i83Var.z(false);
                            return;
                        } catch (Exception e) {
                            i83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final i83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                i83 i83Var = this.b;
                switch (b) {
                    case 0:
                        i83Var.D();
                        return;
                    default:
                        try {
                            i83Var.z(false);
                            return;
                        } catch (Exception e) {
                            i83Var.H = new IOException(e);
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

    public final void A(x23 x23Var, h38 h38Var) {
        h93 h93Var = this.E;
        Uri parse = Uri.parse(x23Var.c);
        Map map = Collections.EMPTY_MAP;
        v2f.l(parse, "The uri must be set.");
        this.F.y0(new i38(h93Var, new n93(parse, 1, null, map, 0L, -1L, null, 1), 5, h38Var), new f83(this), 1);
    }

    public final yf6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        yf6 yf6Var = this.C;
        if (yf6Var != null && !hashMap.containsKey(yf6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                yf6 yf6Var2 = (yf6) this.B.get(i);
                if (yf6Var2.b.equals(this.C.b)) {
                    this.C = yf6Var2;
                    return yf6Var2;
                }
            }
        }
        yf6 yf6Var3 = (yf6) this.B.get(0);
        yf6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            yf6 yf6Var4 = (yf6) this.B.get(i2);
            Long l = (Long) hashMap.get(yf6Var4.b);
            if (l == null) {
                this.C = yf6Var4;
                return yf6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                yf6Var3 = yf6Var4;
            }
        }
        this.C = yf6Var3;
        return yf6Var3;
    }

    public final synchronized void C(xw6 xw6Var) {
        this.S = xw6Var;
    }

    public final void D() {
        yf6 B;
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
        i38 i38Var = new i38(this.E, new n93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        ls9 ls9Var = this.t;
        this.n.getClass();
        this.F.y0(i38Var, ls9Var, 3);
    }

    @Override
    public final boolean a(dx6 dx6Var) {
        yw6 yw6Var = i().b;
        yw6Var.getClass();
        yw6 yw6Var2 = dx6Var.b;
        if (yw6Var2 != null && yw6Var2.a.equals(yw6Var.a) && yw6Var2.e.equals(yw6Var.e) && Objects.equals(yw6Var2.c, yw6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final vx6 c(t37 t37Var, p17 p17Var, long j) {
        int intValue = ((Integer) t37Var.a).intValue() - this.Q;
        xp b = b(t37Var);
        ot3 ot3Var = new ot3(this.d.c, 0, t37Var);
        int i = this.Q + intValue;
        z73 z73Var = this.J;
        t8c t8cVar = this.G;
        long j2 = this.N;
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        d83 d83Var = new d83(i, z73Var, this.o, intValue, this.k, t8cVar, this.m, ot3Var, this.n, b, j2, this.z, p17Var, this.l, this.y, ol8Var);
        this.v.put(i, d83Var);
        return d83Var;
    }

    @Override
    public final synchronized dx6 i() {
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
        rt3 rt3Var = this.m;
        rt3Var.s(myLooper, ol8Var);
        rt3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new p17("DashMediaSource");
        this.I = hic.q(null);
        D();
    }

    @Override
    public final void o(vx6 vx6Var) {
        d83 d83Var = (d83) vx6Var;
        ml8 ml8Var = d83Var.y;
        ml8Var.r = true;
        ml8Var.d.removeCallbacksAndMessages(null);
        for (mj2 mj2Var : d83Var.I) {
            mj2Var.C(d83Var);
        }
        d83Var.H = null;
        this.v.remove(d83Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        p17 p17Var = this.F;
        if (p17Var != null) {
            p17Var.h0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = ks5.u(new yf6(this.D));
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
    public final synchronized void t(dx6 dx6Var) {
        this.R = dx6Var;
        this.S = dx6Var.c;
    }

    public final synchronized xw6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        p17 p17Var = this.F;
        f83 f83Var = new f83(this);
        synchronized (pod.b) {
            z = pod.c;
        }
        if (z) {
            f83Var.a();
            return;
        }
        if (p17Var == null) {
            p17Var = new p17("SntpClient");
        }
        p17Var.y0(new lj5((byte) 26), new v59(f83Var, (byte) 11), 1);
    }

    public final void x(i38 i38Var, long j, long j2) {
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.n.getClass();
        this.r.o(ke6Var, i38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        amd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i83.z(boolean):void");
    }
}
